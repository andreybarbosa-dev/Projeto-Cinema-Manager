import java.util.Scanner;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random random = new Random();
        Map<Integer, Cliente> cadastros = new HashMap<>();

        int opcao = 0;

        while (opcao != 3) {
            System.out.println("\n=== CINEMA MANAGER ===");
            System.out.println("1 - Cadastrar Novo Cliente");
            System.out.println("2 - Buscar Cliente por Código");
            System.out.println("3 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = Integer.parseInt(input.nextLine());

            switch(opcao){
                case 1:
                    System.out.println("\n-- CADASTRANDO CLIENTE --");
                    Cliente novoCliente = new Cliente();

                    System.out.print("Qual é o nome?: ");
                    novoCliente.nome = input.nextLine();

                    System.out.println("Qual a data de Nascimento?: ");
                    novoCliente.dataDeNascimento = input.nextLine();

                    System.out.println("Qual é o RG?: ");
                    novoCliente.rg = input.nextLine();

                    System.out.println("Qual filme verá dessa vez?: ");
                    String filmeCliente = input.nextLine();
                    novoCliente.filmesAssistidos.add(filmeCliente);

                    int codigoAleatorio = random.nextInt(9000) + 1000;
                    novoCliente.codigoCliente = codigoAleatorio;

                    cadastros.put(novoCliente.codigoCliente, novoCliente);

                    System.out.println("O código de acesso do cliente é: "+ novoCliente.codigoCliente);
                    break;

                case 2:
                    System.out.println("\n-- BUSCANDO CLIENTE --");
                    System.out.println("Qual é o seu código de cliente: ");

                    int codigoDigitado = Integer.parseInt(input.nextLine());

                    Cliente clienteBuscado = cadastros.get(codigoDigitado);

                    //tratamento de erro
                    if (clienteBuscado != null){
                        System.out.println("\n=== Cliente Encontrado ===");
                        System.out.println("Nome: " + clienteBuscado.nome);
                        System.out.println("Data de nascimento: " + clienteBuscado.dataDeNascimento);
                        System.out.println("RG: " + clienteBuscado.rg);
                        System.out.println("Histórico antigo de Filmes: " + clienteBuscado.filmesAssistidos);
                        System.out.println("Qual filme verá dessa vez? : ");
                        String novoFilme = input.nextLine();
                        clienteBuscado.filmesAssistidos.add(novoFilme);
                        System.out.println("Filme de Hoje: "+ novoFilme);
                        System.out.println("Lista Atualizada de Filmes: " + clienteBuscado.filmesAssistidos);
                    }
                    else{
                        System.out.println("O codigo digitado não existe: " + codigoDigitado);
                    }
                    break;

                case 3:
                    System.out.println("É Hora de dar Tchau !! Até Logo.");
                    break;

                default:
                    System.out.println("Digite uma opção correspondente 1,2 ou 3.");
                    break;
            }

        }

    }


}