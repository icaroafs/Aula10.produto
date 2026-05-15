public class App {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
        Produto produto = new Produto();
        produto.nome = "Caneta Preta";
        produto.preco = 4.99;
        produto.quantidadeEstoque = 300;

        produto.vender(30);
        produto.exibirInformacoes();
    }
}