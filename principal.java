public class principal {
    public static void main(String[] args) {
        BST arvore = new BST();
        int[] chaves = {50, 30, 70, 20, 40, 60, 80};

        for (int chave : chaves) {
            arvore.inserir(chave);
        }
        System.out.print("Árvore em ordem crescente: ");
        arvore.emOrdem();

        System.out.println("Buscar 40: " + arvore.buscar(40));
        System.out.println("Buscar 99: " + arvore.buscar(99));

    }
}