/*
 
 * Integrantes: Lucas dos Santos Manoel Sperandio Locateli (RA: 10734907) | Fernanda Maffei Fabretti (RA: 10409067)
 */

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {
    private static ABB abb = new ABB();
    private static AVL avl = new AVL();
    private static Scanner teclado = new Scanner(System.in);
    private static int proximoCodigo = 0;

    public static void main(String[] args) {
        System.out.println("========== FESTIVAL RAÍZES · CHECK-IN ==========");
        boolean continuar = true;
        while (continuar) {
            mostrarMenu();
            System.out.print("Opção: ");
            String linha = teclado.nextLine().trim();
            int opcao;
            try { opcao = Integer.parseInt(linha); }
            catch (NumberFormatException e) { System.out.println("  Opção inválida."); continue; }

            switch (opcao) {
                case 1: carregarArquivo(); break;
                case 2: checkIn(); break;
                case 3: venderIngresso(); break;
                case 4: cancelarIngresso(); break;
                case 5: consultaFaixa(); break;
                case 6: painel(); break;
                case 7:
                    System.out.println("  Até o próximo festival!");
                    continuar = false;
                    break;
                default: System.out.println("  Opção inválida.");
            }
            System.out.println();
        }
    }

    private static void mostrarMenu() {
        System.out.println("1) Carregar arquivo      2) Check-in");
        System.out.println("3) Venda na portaria     4) Cancelamento");
        System.out.println("5) Consulta por faixa    6) Painel");
        System.out.println("7) Sair");
    }

    private static boolean exigirIngressos() {
        if (abb.getTamanho() == 0) {
            System.out.println("  Nenhum ingresso cadastrado. Carregue um arquivo primeiro (opcao 1).");
            return false;
        }
        return true;
    }

    private static void carregarArquivo() {
        System.out.print("Arquivo: ");
        String nomeArquivo = teclado.nextLine().trim();
        ABB novaABB = new ABB();
        AVL novaAVL = new AVL();
        int carregados = 0, ignorados = 0, linhaNumero = 0;
        int maiorCodigo = 0;
        try (Scanner leitor = new Scanner(new File(nomeArquivo), "UTF-8")) {
            while (leitor.hasNextLine()) {
                String linha = leitor.nextLine();
                linhaNumero++;
                if (linha.trim().isEmpty()) {
                    System.out.println("  Aviso: linha " + linhaNumero + " ignorada (linha vazia)");
                    ignorados++;
                    continue;
                }
                String[] campos = linha.split(";", -1);
                if (campos.length != 4) {
                    System.out.println("  Aviso: linha " + linhaNumero + " ignorada (" +
                            campos.length + " campos; esperado 4)");
                    ignorados++;
                    continue;
                }
                int codigo;
                try { codigo = Integer.parseInt(campos[0].trim()); }
                catch (NumberFormatException e) {
                    System.out.println("  Aviso: linha " + linhaNumero +
                            " ignorada (codigo nao numerico: \"" + campos[0].trim() + "\")");
                    ignorados++;
                    continue;
                }
                if (novaABB.busca(codigo) != null) {
                    System.out.println("  Aviso: linha " + linhaNumero +
                            " ignorada (codigo " + codigo + " repetido)");
                    ignorados++;
                    continue;
                }
                Ingresso ingresso = new Ingresso(codigo, campos[1].trim(),
                        campos[2].trim(), campos[3].trim());
                novaABB.insere(ingresso);
                novaAVL.insere(ingresso);
                carregados++;
                if (codigo > maiorCodigo) maiorCodigo = codigo;
            }
            abb = novaABB;
            avl = novaAVL;
            proximoCodigo = maiorCodigo + 1;
            System.out.println("  Carga concluída: " + carregados +
                    " ingressos carregados, " + ignorados + " linhas ignoradas.");
        } catch (FileNotFoundException e) {
            System.out.println("  Erro: arquivo nao encontrado. As arvores atuais foram mantidas.");
        }
    }

    private static void checkIn() {
        if (!exigirIngressos()) return;
        int codigo = lerInteiro("Codigo: ");
        int compAVL = avl.contaComparacoes(codigo);
        int compABB = abb.contaComparacoes(codigo);
        Node encontrado = avl.busca(codigo);
        if (encontrado == null) {
            System.out.println("  INVÁLIDO: código " + codigo + " inexistente");
        } else {
            Ingresso i = encontrado.getIngresso();
            if (i.isEntrou()) {
                System.out.println("  ALERTA: ingresso " + codigo + " JÁ UTILIZADO (" + i.getNome() + ")");
            } else {
                i.setEntrou(true);
                System.out.println("  VÁLIDO: " + i.getNome() + " | " + i.getSetor() + " | " + i.getDia());
            }
        }
        System.out.println("  Comparações: AVL = " + compAVL + " | ABB = " + compABB);
    }

    private static void venderIngresso() {
        if (!exigirIngressos()) return;
        System.out.print("Nome: ");
        String nome = teclado.nextLine().trim();
        System.out.print("Setor: ");
        String setor = teclado.nextLine().trim();
        System.out.print("Dia: ");
        String dia = teclado.nextLine().trim();
        Ingresso novo = new Ingresso(proximoCodigo, nome, setor, dia);
        abb.insere(novo);
        avl.iniciarOperacao();
        avl.insere(novo);
        System.out.println("  Ingresso " + proximoCodigo + " emitido para " +
                nome + " | " + setor + " | " + dia);
        System.out.println("  Rotações na AVL: " + avl.getRotacoesDaOperacao());
        proximoCodigo++;
    }

    private static void cancelarIngresso() {
        if (!exigirIngressos()) return;
        int codigo = lerInteiro("Codigo: ");
        Node no = avl.busca(codigo);
        if (no == null) {
            System.out.println("  Ingresso " + codigo + " inexistente; cancelamento nao realizado.");
            return;
        }
        Ingresso i = no.getIngresso();
        if (i.isEntrou()) {
            System.out.println("  Ingresso " + codigo + " já foi usado na entrada; não pode ser cancelado.");
            return;
        }
        String nome = i.getNome();
        abb.remove(codigo);
        avl.iniciarOperacao();
        avl.remove(codigo);
        System.out.println("  Ingresso " + codigo + " (" + nome + ") cancelado.");
        System.out.println("  Rotações na AVL: " + avl.getRotacoesDaOperacao());
    }

    private static void consultaFaixa() {
        if (!exigirIngressos()) return;
        int inicio = lerInteiro("Inicio da faixa: ");
        int fim = lerInteiro("Fim da faixa: ");
        if (inicio > fim) {
            System.out.println("  Faixa invalida: o inicio deve ser menor ou igual ao fim.");
            return;
        }
        int[] quantidade = new int[1];
        avl.consultaFaixa(avl.getRoot(), inicio, fim, quantidade);
        System.out.println("  " + quantidade[0] + " ingresso(s) entre " + inicio + " e " + fim + ".");
    }

    private static void painel() {
        if (!exigirIngressos()) return;
        Node raiz = avl.getRoot();
        int fb = avl.fatorBalanceamento(raiz);
        int entradas = avl.contarEntradas();
        System.out.println("  Ingressos cadastrados: " + abb.getTamanho());
        System.out.println("  Altura ABB: " + abb.altura(abb.getRoot()) +
                " | Altura AVL: " + avl.alturaRaiz());
        System.out.println("  Raiz da AVL: " + raiz.getElemento() + " (fb = " + fb + ")");
        System.out.println("  Rotações: RSE = " + avl.getRSE() + " | RSD = " + avl.getRSD() +
                " | RDE = " + avl.getRDE() + " | RDD = " + avl.getRDD());
        System.out.println("  Check-ins: " + entradas + " realizados | " +
                (abb.getTamanho() - entradas) + " restantes");
        System.out.println();
        avl.relatorioPublico();
    }

    private static int lerInteiro(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String texto = teclado.nextLine().trim();
            try { return Integer.parseInt(texto); }
            catch (NumberFormatException e) { System.out.println("  Digite um numero inteiro valido."); }
        }
    }
}
