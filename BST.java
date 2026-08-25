public class BST {
    private No raiz;

    public void inserir(int chave) {
        raiz = inserir(raiz, chave);
    }

    private No inserir(No no, int chave) {
        if (no == null) {
            return new No(chave);
        }

        if (chave < no.chave) {
            no.esquerda = inserir(no.esquerda, chave);
        } else if (chave > no.chave) {
            no.direita = inserir(no.direita, chave);
        }

        return no;
    }

    public boolean buscar(int chave) {
        return buscar(raiz, chave);
    }

    private boolean buscar(No no, int chave) {
        if (no == null) {
            return false;
        }

        if (chave == no.chave) {
            return true;
        }

        if (chave < no.chave) {
            return buscar(no.esquerda, chave);
        } else {
            return buscar(no.direita, chave);
        }
    }

    public void emOrdem() {
        emOrdem(raiz);
        System.out.println();
    }

    private void emOrdem(No no) {
        if (no != null) {
            emOrdem(no.esquerda);
            System.out.print(no.chave + " ");
            emOrdem(no.direita);
        }
    }
} 