import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Biblioteca biblioteca = new Biblioteca();

        int opcao;
        do {
            System.out.println("\n=== MENU BIBLIOTECA ===");
            System.out.println("1. Adicionar livro");
            System.out.println("2. Listar livros disponíveis");
            System.out.println("3. Emprestar livro");
            System.out.println("4. Devolver livro");
            System.out.println("5. Aplicar desconto");
            System.out.println("6. Calcular valor total");
            System.out.println("0. Sair");
            System.out.print("Escolha: ");
            opcao = scanner.nextInt();
            scanner.nextLine(); // limpar buffer

            switch (opcao) {
                case 1:
                    System.out.print("Título: ");
                    String titulo = scanner.nextLine();
                    System.out.print("Autor: ");
                    String autor = scanner.nextLine();
                    System.out.print("Ano de publicação: ");
                    int ano = scanner.nextInt();
                    System.out.print("Preço: ");
                    double preco = scanner.nextDouble();

                    Livro livro = new Livro(titulo, autor, ano, preco);
                    biblioteca.adicionarLivro(livro);
                    break;

                case 2:
                    biblioteca.listarLivrosDisponiveis();
                    break;

                case 3:
                    System.out.print("Digite o título do livro para emprestar: ");
                    String tituloEmprestar = scanner.nextLine();
                    Livro livroEmp = biblioteca.buscarLivroPorTitulo(tituloEmprestar);
                    if (livroEmp != null) {
                        livroEmp.emprestar();
                    } else {
                        System.out.println("Livro não encontrado.");
                    }
                    break;

                case 4:
                    System.out.print("Digite o título do livro para devolver: ");
                    String tituloDevolver = scanner.nextLine();
                    Livro livroDev = biblioteca.buscarLivroPorTitulo(tituloDevolver);
                    if (livroDev != null) {
                        livroDev.devolver();
                    } else {
                        System.out.println("Livro não encontrado.");
                    }
                    break;

                case 5:
                    System.out.print("Digite o título do livro para aplicar desconto: ");
                    String tituloDesc = scanner.nextLine();
                    Livro livroDesc = biblioteca.buscarLivroPorTitulo(tituloDesc);
                    if (livroDesc != null) {
                        System.out.print("Digite o percentual de desconto: ");
                        double perc = scanner.nextDouble();
                        livroDesc.aplicarDesconto(perc);
                    } else {
                        System.out.println("Livro não encontrado.");
                    }
                    break;

                case 6:
                    System.out.println("Valor total dos livros: R$ " + biblioteca.calcularValorTotal());
                    break;

                case 0:
                    System.out.println("Encerrando programa...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        scanner.close();
    }
}
