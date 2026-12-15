/*
 
 
 * Integrantes: Lucas dos Santos Manoel Sperandio Locateli (RA: 10734907) | Fernanda Maffei Fabretti (RA: 10409067)
 */

public class AVL {
    private Node root;
    private int tamanho;
    private int rse, rsd, rde, rdd;
    private StringBuilder rotacoesDaOperacao;

    public AVL() {
        root = null; tamanho = 0;
        rse = rsd = rde = rdd = 0;
        rotacoesDaOperacao = new StringBuilder();
    }

    public Node getRoot() { return root; }
    public int getTamanho() { return tamanho; }
    public int getRSE() { return rse; }
    public int getRSD() { return rsd; }
    public int getRDE() { return rde; }
    public int getRDD() { return rdd; }
    public void iniciarOperacao() { rotacoesDaOperacao.setLength(0); }
    public String getRotacoesDaOperacao() {
        return rotacoesDaOperacao.length() == 0 ? "nenhuma" : rotacoesDaOperacao.toString();
    }

    private int altura(Node n) { return n == null ? 0 : n.getAltura(); }
    public int alturaRaiz() { return altura(root); }
    public int fatorBalanceamento(Node n) {
        return n == null ? 0 : altura(n.getDireito()) - altura(n.getEsquerdo());
    }
    private void atualizar(Node n) {
        n.setAltura(1 + Math.max(altura(n.getEsquerdo()), altura(n.getDireito())));
    }

    public Node busca(int codigo) {
        Node atual = root;
        while (atual != null && atual.getElemento() != codigo) {
            if (codigo < atual.getElemento()) atual = atual.getEsquerdo();
            else atual = atual.getDireito();
        }
        return atual;
    }

    public int contaComparacoes(int codigo) {
        int comparacoes = 0;
        Node atual = root;
        while (atual != null) {
            comparacoes++;
            if (codigo == atual.getElemento()) break;
            if (codigo < atual.getElemento()) atual = atual.getEsquerdo();
            else atual = atual.getDireito();
        }
        return comparacoes;
    }

    private Node ligarNoPai(Node antigo, Node novo) {
        Node pai = antigo.getPai();
        novo.setPai(pai);
        if (pai == null) root = novo;
        else if (antigo == pai.getEsquerdo()) pai.setEsquerdo(novo);
        else pai.setDireito(novo);
        return novo;
    }

    private Node rotacaoEsquerda(Node x) {
        Node y = x.getDireito();
        Node beta = y.getEsquerdo();
        ligarNoPai(x, y);
        y.setEsquerdo(x); x.setPai(y);
        x.setDireito(beta);
        if (beta != null) beta.setPai(x);
        atualizar(x); atualizar(y);
        return y;
    }

    private Node rotacaoDireita(Node y) {
        Node x = y.getEsquerdo();
        Node beta = x.getDireito();
        ligarNoPai(y, x);
        x.setDireito(y); y.setPai(x);
        y.setEsquerdo(beta);
        if (beta != null) beta.setPai(y);
        atualizar(y); atualizar(x);
        return x;
    }

    private void registrar(String tipo, int codigo) {
        if (rotacoesDaOperacao.length() > 0) rotacoesDaOperacao.append(", ");
        rotacoesDaOperacao.append(tipo).append(" no ").append(codigo);
    }

    private Node rebalancear(Node z) {
        atualizar(z);
        int fb = fatorBalanceamento(z);
        if (fb < -1) {
            if (fatorBalanceamento(z.getEsquerdo()) <= 0) {
                int chave = z.getElemento();
                registrar("RSD", chave); rsd++;
                return rotacaoDireita(z);
            } else {
                int chave = z.getElemento();
                registrar("RDD", chave); rdd++;
                rotacaoEsquerda(z.getEsquerdo());
                return rotacaoDireita(z);
            }
        }
        if (fb > 1) {
            if (fatorBalanceamento(z.getDireito()) >= 0) {
                int chave = z.getElemento();
                registrar("RSE", chave); rse++;
                return rotacaoEsquerda(z);
            } else {
                int chave = z.getElemento();
                registrar("RDE", chave); rde++;
                rotacaoDireita(z.getDireito());
                return rotacaoEsquerda(z);
            }
        }
        return z;
    }

    public boolean insere(Ingresso ingresso) {
        int codigo = ingresso.getCodigo();
        if (root == null) { root = new Node(ingresso); tamanho++; return true; }
        Node pai = null, atual = root;
        while (atual != null) {
            pai = atual;
            if (codigo == atual.getElemento()) return false;
            atual = codigo < atual.getElemento() ? atual.getEsquerdo() : atual.getDireito();
        }
        Node novo = new Node(ingresso);
        novo.setPai(pai);
        if (codigo < pai.getElemento()) pai.setEsquerdo(novo);
        else pai.setDireito(novo);
        tamanho++;
        Node subir = pai;
        while (subir != null) {
            Node raizSubarvore = rebalancear(subir);
            subir = raizSubarvore.getPai();
        }
        return true;
    }

    private Node minimo(Node n) {
        while (n.getEsquerdo() != null) n = n.getEsquerdo();
        return n;
    }

    public boolean remove(int codigo) {
        Node z = busca(codigo);
        if (z == null) return false;
        if (z.getEsquerdo() != null && z.getDireito() != null) {
            Node sucessor = minimo(z.getDireito());
            z.setIngresso(sucessor.getIngresso());
            z = sucessor;
        }
        Node filho = z.getEsquerdo() != null ? z.getEsquerdo() : z.getDireito();
        Node pai = z.getPai();
        if (filho != null) filho.setPai(pai);
        if (pai == null) root = filho;
        else if (z == pai.getEsquerdo()) pai.setEsquerdo(filho);
        else pai.setDireito(filho);
        tamanho--;
        Node subir = pai;
        while (subir != null) {
            Node raizSubarvore = rebalancear(subir);
            subir = raizSubarvore.getPai();
        }
        return true;
    }

    
    public void consultaFaixa(Node n, int inicio, int fim, int[] quantidade) {
        if (n == null) return;
        int codigo = n.getElemento();
        if (codigo > inicio) consultaFaixa(n.getEsquerdo(), inicio, fim, quantidade);
        if (codigo >= inicio && codigo <= fim) {
            Ingresso i = n.getIngresso();
            System.out.printf("  %d | %s | %s | %s%s%n", i.getCodigo(), i.getNome(),
                    i.getSetor(), i.getDia(), i.isEntrou() ? " | já entrou" : "");
            quantidade[0]++;
        }
        if (codigo < fim) consultaFaixa(n.getDireito(), inicio, fim, quantidade);
    }

    public int contarEntradas() {
        int[] contagem = new int[1];
        contarEntradas(root, contagem);
        return contagem[0];
    }
    private void contarEntradas(Node n, int[] contagem) {
        if (n == null) return;
        if (n.getIngresso().isEntrou()) contagem[0]++;
        contarEntradas(n.getEsquerdo(), contagem);
        contarEntradas(n.getDireito(), contagem);
    }

    
    public void relatorioPublico() {
        String[] setores = {"Pista", "Pista Premium", "Arquibancada", "Camarote"};
        String[] dias = {"Sexta", "Sábado", "Domingo"};
        int[][] total = new int[setores.length][dias.length];
        int[][] entradas = new int[setores.length][dias.length];
        acumularRelatorio(root, setores, dias, total, entradas);
        System.out.println("  RELATÓRIO DE PÚBLICO POR SETOR E DIA");
        System.out.printf("  %-20s %-10s %10s %12s%n", "Setor", "Dia", "Ingressos", "Check-ins");
        for (int s = 0; s < setores.length; s++) {
            for (int d = 0; d < dias.length; d++) {
                System.out.printf("  %-20s %-10s %10d %12d%n",
                        setores[s], dias[d], total[s][d], entradas[s][d]);
            }
        }
        System.out.println("  Total de ingressos: " + tamanho);
        System.out.println("  Total de check-ins: " + contarEntradas());
    }

    private void acumularRelatorio(Node n, String[] setores, String[] dias,
                                   int[][] total, int[][] entradas) {
        if (n == null) return;
        Ingresso i = n.getIngresso();
        int s = indice(setores, i.getSetor());
        int d = indice(dias, i.getDia());
        if (s >= 0 && d >= 0) {
            total[s][d]++;
            if (i.isEntrou()) entradas[s][d]++;
        }
        acumularRelatorio(n.getEsquerdo(), setores, dias, total, entradas);
        acumularRelatorio(n.getDireito(), setores, dias, total, entradas);
    }

    private int indice(String[] valores, String procurado) {
        for (int i = 0; i < valores.length; i++)
            if (valores[i].equalsIgnoreCase(procurado)) return i;
        return -1;
    }
}
