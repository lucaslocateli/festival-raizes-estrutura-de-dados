/*
 
 * Integrantes: Lucas dos Santos Manoel Sperandio Locateli (RA: 10734907) | Fernanda Maffei Fabretti (RA: 10409067)
*/

public class ABB {
    private Node root;
    private int tamanho;

    public ABB() { root = null; tamanho = 0; }
    public Node getRoot() { return root; }
    public boolean isEmpty() { return root == null; }
    public int getTamanho() { return tamanho; }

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

    public boolean insere(Ingresso ingresso) {
        Node pai = null;
        Node atual = root;
        int codigo = ingresso.getCodigo();
        while (atual != null) {
            pai = atual;
            if (codigo == atual.getElemento()) return false;
            if (codigo < atual.getElemento()) atual = atual.getEsquerdo();
            else atual = atual.getDireito();
        }
        Node novo = new Node(ingresso);
        novo.setPai(pai);
        if (pai == null) root = novo;
        else if (codigo < pai.getElemento()) pai.setEsquerdo(novo);
        else pai.setDireito(novo);
        tamanho++;
        return true;
    }

    public Node minimo(Node x) {
        if (x == null) return null;
        while (x.getEsquerdo() != null) x = x.getEsquerdo();
        return x;
    }

    public Node maximo(Node x) {
        if (x == null) return null;
        while (x.getDireito() != null) x = x.getDireito();
        return x;
    }

    public Node sucessor(Node x) {
        if (x == null) return null;
        if (x.getDireito() != null) return minimo(x.getDireito());
        Node y = x.getPai();
        while (y != null && x == y.getDireito()) {
            x = y;
            y = y.getPai();
        }
        return y;
    }

    public boolean remove(int codigo) {
        Node z = busca(codigo);
        if (z == null) return false;
        if (z.getEsquerdo() != null && z.getDireito() != null) {
            Node s = minimo(z.getDireito());
            z.setIngresso(s.getIngresso());
            z = s;
        }
        Node filho = (z.getEsquerdo() != null) ? z.getEsquerdo() : z.getDireito();
        Node pai = z.getPai();
        if (filho != null) filho.setPai(pai);
        if (pai == null) root = filho;
        else if (z == pai.getEsquerdo()) pai.setEsquerdo(filho);
        else pai.setDireito(filho);
        tamanho--;
        return true;
    }

    
    public int altura(Node inicio) {
        if (inicio == null) return 0;
        Node[] nos = new Node[tamanho + 1];
        int[] niveis = new int[tamanho + 1];
        int topo = 0;
        int maior = 0;
        nos[topo] = inicio;
        niveis[topo++] = 1;
        while (topo > 0) {
            topo--;
            Node atual = nos[topo];
            int nivel = niveis[topo];
            if (nivel > maior) maior = nivel;
            if (atual.getEsquerdo() != null) {
                nos[topo] = atual.getEsquerdo();
                niveis[topo++] = nivel + 1;
            }
            if (atual.getDireito() != null) {
                nos[topo] = atual.getDireito();
                niveis[topo++] = nivel + 1;
            }
        }
        return maior;
    }

    public int contaNos(Node inicio) {
        if (inicio == null) return 0;
        int total = 0;
        Node[] pilha = new Node[tamanho + 1];
        int topo = 0;
        pilha[topo++] = inicio;
        while (topo > 0) {
            Node atual = pilha[--topo];
            total++;
            if (atual.getEsquerdo() != null) pilha[topo++] = atual.getEsquerdo();
            if (atual.getDireito() != null) pilha[topo++] = atual.getDireito();
        }
        return total;
    }

    public void emOrdem(Node inicio) {
        Node[] pilha = new Node[tamanho + 1];
        int topo = 0;
        Node atual = inicio;
        while (atual != null || topo > 0) {
            while (atual != null) { pilha[topo++] = atual; atual = atual.getEsquerdo(); }
            atual = pilha[--topo];
            System.out.print(atual.getElemento() + " ");
            atual = atual.getDireito();
        }
    }

    public void preOrdem(Node inicio) {
        if (inicio == null) return;
        Node[] pilha = new Node[tamanho + 1];
        int topo = 0;
        pilha[topo++] = inicio;
        while (topo > 0) {
            Node atual = pilha[--topo];
            System.out.print(atual.getElemento() + " ");
            if (atual.getDireito() != null) pilha[topo++] = atual.getDireito();
            if (atual.getEsquerdo() != null) pilha[topo++] = atual.getEsquerdo();
        }
    }

    public void posOrdem(Node inicio) {
        if (inicio == null) return;
        Node[] pilha = new Node[tamanho + 1];
        Node[] saida = new Node[tamanho + 1];
        int topo = 0, qtd = 0;
        pilha[topo++] = inicio;
        while (topo > 0) {
            Node atual = pilha[--topo];
            saida[qtd++] = atual;
            if (atual.getEsquerdo() != null) pilha[topo++] = atual.getEsquerdo();
            if (atual.getDireito() != null) pilha[topo++] = atual.getDireito();
        }
        while (qtd > 0) System.out.print(saida[--qtd].getElemento() + " ");
    }
}
