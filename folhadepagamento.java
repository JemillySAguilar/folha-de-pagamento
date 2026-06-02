import java.util.ArrayList;
import java.util.Scanner;

public class folhadepagamento {

    static final double SALARIO_BASE = 2000.00;

    static ArrayList<String> listaNomes = new ArrayList<>();
    static ArrayList<String> listaMatriculas = new ArrayList<>();
    static ArrayList<Integer> listaTipos = new ArrayList<>();
    static ArrayList<Double> listaSalarios = new ArrayList<>();
    static ArrayList<Double> listaVendas = new ArrayList<>();
    static ArrayList<Double> listaPercentuais = new ArrayList<>();
    static ArrayList<Double> listaValorPeca = new ArrayList<>();
    static ArrayList<Integer> listaQtdProduzida = new ArrayList<>();

    private static boolean matriculaExiste(String matricula) {
        return listaMatriculas.contains(matricula);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcao = -1;

        loop:
        do {
            exibirMenu();

            try {
                opcao = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("\nEntrada inválida! Digite apenas números.");
                opcao = -1;
            }

            switch (opcao) {
                case 1: cadastrarFuncionarioPadrao(scanner); break;
                case 2: cadastrarFuncionarioComissionado(scanner); break;
                case 3: cadastrarFuncionarioProducao(scanner); break;
                case 4: gerarFolhaPagamento(scanner); break;
                case 0:
                    encerrarPrograma();
                    break loop;
                case -1: break;
                default:
                    System.out.println("\n========================================");
                    System.out.println("           OPÇÃO INVÁLIDA!");
                    System.out.println("========================================");
                    System.out.println("  1 - Cadastrar Funcionário Padrão");
                    System.out.println("  2 - Cadastrar Funcionário Comissionado");
                    System.out.println("  3 - Cadastrar Funcionário Produção");
                    System.out.println("  4 - Gerar Folha de Pagamento");
                    System.out.println("  0 - Sair do Programa");
                    System.out.println("========================================");
                    System.out.print("Escolha uma opção: ");
                    try {
                        opcao = Integer.parseInt(scanner.nextLine().trim());
                        if (opcao == 1) cadastrarFuncionarioPadrao(scanner);
                        else if (opcao == 2) cadastrarFuncionarioComissionado(scanner);
                        else if (opcao == 3) cadastrarFuncionarioProducao(scanner);
                        else if (opcao == 4) gerarFolhaPagamento(scanner);
                        else if (opcao == 0) { encerrarPrograma(); break loop; }
                    } catch (NumberFormatException e) {
                        System.out.println("\nEntrada inválida! Digite apenas números.");
                        opcao = -1;
                    }
                    break;
            }

        } while (opcao != 0);

        scanner.close();
    }

    public static void exibirMenu() {
        System.out.println("\n========================================");
        System.out.println("   SISTEMA DE FOLHA DE PAGAMENTO");
        System.out.println("========================================");
        System.out.println("1 - Cadastrar Funcionário Padrão");
        System.out.println("2 - Cadastrar Funcionário Comissionado");
        System.out.println("3 - Cadastrar Funcionário Produção");
        System.out.println("4 - Gerar Folha de Pagamento");
        System.out.println("0 - Sair do Programa");
        System.out.println("========================================");
        System.out.print("Escolha uma opção: ");
    }

    public static void encerrarPrograma() {
        System.out.println("\n========================================");
        System.out.println("         SISTEMA ENCERRADO");
        System.out.println("========================================");
        System.out.println("  Obrigado por usar o sistema!");
        System.out.println("  Até logo!");
        System.out.println("========================================");
    }

    public static void cadastrarFuncionarioPadrao(Scanner scanner) {
        String continuar = "s";

        while (continuar.equalsIgnoreCase("s")) {
            System.out.println("\n========================================");
            System.out.println("   CADASTRO - FUNCIONÁRIO PADRÃO");
            System.out.println("========================================");

            System.out.print("Nome: ");
            String nome = scanner.nextLine();

            System.out.print("Matrícula: ");
            String matricula = scanner.nextLine();

            if (matriculaExiste(matricula)) {
                System.out.println("\nMatrícula já cadastrada! Tente outra.");
                continue;
            }

            double salarioFinal = SALARIO_BASE;

            listaNomes.add(nome);
            listaMatriculas.add(matricula);
            listaTipos.add(1);
            listaSalarios.add(salarioFinal);
            listaVendas.add(0.0);
            listaPercentuais.add(0.0);
            listaValorPeca.add(0.0);
            listaQtdProduzida.add(0);

            System.out.println("\n========================================");
            System.out.println("        CADASTRO REALIZADO!");
            System.out.println("========================================");
            System.out.printf("Nome       : %s%n", nome);
            System.out.printf("Matrícula  : %s%n", matricula);
            System.out.printf("Salário    : R$ %.2f%n", salarioFinal);
            System.out.println("========================================");

            System.out.print("\nDeseja cadastrar outro funcionário padrão? (s/n): ");
            continuar = scanner.nextLine();
        }

        System.out.println("\nRetornando ao menu principal...");
    }

    public static void cadastrarFuncionarioComissionado(Scanner scanner) {
        String continuar = "s";

        while (continuar.equalsIgnoreCase("s")) {
            System.out.println("\n========================================");
            System.out.println("  CADASTRO - FUNCIONÁRIO COMISSIONADO");
            System.out.println("========================================");

            System.out.print("Nome: ");
            String nome = scanner.nextLine();

            System.out.print("Matrícula: ");
            String matricula = scanner.nextLine();

            if (matriculaExiste(matricula)) {
                System.out.println("\nMatrícula já cadastrada! Tente outra.");
                continue;
            }

            System.out.print("Valor das vendas: ");
            double vendas = scanner.nextDouble();
            scanner.nextLine();

            System.out.print("Comissão percentual (ex: 15 ou 15%): ");
            String percInput = scanner.nextLine().trim().replace("%", "");
            double percentual = Double.parseDouble(percInput);

            double comissao = (vendas * percentual) / 100;
            double salarioFinal = SALARIO_BASE + comissao;

            listaNomes.add(nome);
            listaMatriculas.add(matricula);
            listaTipos.add(2);
            listaSalarios.add(salarioFinal);
            listaVendas.add(vendas);
            listaPercentuais.add(percentual);
            listaValorPeca.add(0.0);
            listaQtdProduzida.add(0);

            System.out.println("\n========================================");
            System.out.println("        CADASTRO REALIZADO!");
            System.out.println("========================================");
            System.out.printf("Nome       : %s%n", nome);
            System.out.printf("Matrícula  : %s%n", matricula);
            System.out.printf("Vendas     : R$ %.2f%n", vendas);
            System.out.printf("Comissão   : %.1f%% = R$ %.2f%n", percentual, comissao);
            System.out.printf("Salário    : R$ %.2f%n", salarioFinal);
            System.out.println("========================================");

            System.out.print("\nDeseja cadastrar outro funcionário comissionado? (s/n): ");
            continuar = scanner.nextLine();
        }

        System.out.println("\nRetornando ao menu principal...");
    }

    public static void cadastrarFuncionarioProducao(Scanner scanner) {
        String continuar = "s";

        while (continuar.equalsIgnoreCase("s")) {
            System.out.println("\n========================================");
            System.out.println("   CADASTRO - FUNCIONÁRIO PRODUÇÃO");
            System.out.println("========================================");

            System.out.print("Nome: ");
            String nome = scanner.nextLine();

            System.out.print("Matrícula: ");
            String matricula = scanner.nextLine();

            if (matriculaExiste(matricula)) {
                System.out.println("\nMatrícula já cadastrada! Tente outra.");
                continue;
            }

            System.out.print("Valor por peça: ");
            double valorPeca = scanner.nextDouble();

            System.out.print("Quantidade produzida: ");
            int qtdProduzida = scanner.nextInt();
            scanner.nextLine();

            double bonus = valorPeca * qtdProduzida;
            double salarioFinal = SALARIO_BASE + bonus;

            listaNomes.add(nome);
            listaMatriculas.add(matricula);
            listaTipos.add(3);
            listaSalarios.add(salarioFinal);
            listaVendas.add(0.0);
            listaPercentuais.add(0.0);
            listaValorPeca.add(valorPeca);
            listaQtdProduzida.add(qtdProduzida);

            System.out.println("\n========================================");
            System.out.println("        CADASTRO REALIZADO!");
            System.out.println("========================================");
            System.out.printf("Nome       : %s%n", nome);
            System.out.printf("Matrícula  : %s%n", matricula);
            System.out.printf("Valor/Peça : R$ %.2f%n", valorPeca);
            System.out.printf("Quantidade : %d%n", qtdProduzida);
            System.out.printf("Bônus      : R$ %.2f%n", bonus);
            System.out.printf("Salário    : R$ %.2f%n", salarioFinal);
            System.out.println("========================================");

            System.out.print("\nDeseja cadastrar outro funcionário de produção? (s/n): ");
            continuar = scanner.nextLine();
        }

        System.out.println("\nRetornando ao menu principal...");
    }

    public static void gerarFolhaPagamento(Scanner scanner) {
        if (listaNomes.isEmpty()) {
            System.out.println("\n========================================");
            System.out.println("         FOLHA DE PAGAMENTO");
            System.out.println("========================================");
            System.out.println("  Nenhum colaborador cadastrado ainda!");
            System.out.println("========================================");
            return;
        }

        System.out.println("\n========================================");
        System.out.println("         FOLHA DE PAGAMENTO");
        System.out.println("========================================");

        double totalFolha = 0;

        for (int i = 0; i < listaNomes.size(); i++) {
            String tipoDescricao;
            if (listaTipos.get(i) == 1) tipoDescricao = "Padrão";
            else if (listaTipos.get(i) == 2) tipoDescricao = "Comissionado";
            else tipoDescricao = "Produção";

            System.out.println("----------------------------------------");
            System.out.printf("Matrícula  : %s%n", listaMatriculas.get(i));
            System.out.printf("Nome       : %s%n", listaNomes.get(i));
            System.out.printf("Tipo       : %s%n", tipoDescricao);
            System.out.printf("Salário Base: R$ %.2f%n", SALARIO_BASE);

            if (listaTipos.get(i) == 2) {
                double comissao = (listaVendas.get(i) * listaPercentuais.get(i)) / 100;
                System.out.printf("Vendas     : R$ %.2f%n", listaVendas.get(i));
                System.out.printf("Comissão   : %.1f%% = R$ %.2f%n", listaPercentuais.get(i), comissao);
            } else if (listaTipos.get(i) == 3) {
                double bonus = listaValorPeca.get(i) * listaQtdProduzida.get(i);
                System.out.printf("Valor/Peça : R$ %.2f%n", listaValorPeca.get(i));
                System.out.printf("Quantidade : %d%n", listaQtdProduzida.get(i));
                System.out.printf("Bônus      : R$ %.2f%n", bonus);
            }

            System.out.printf(">> SALÁRIO FINAL: R$ %.2f%n", listaSalarios.get(i));
            totalFolha += listaSalarios.get(i);
        }

        System.out.println("========================================");
        System.out.printf("Total de colaboradores: %d%n", listaNomes.size());
        System.out.printf("TOTAL DA FOLHA        : R$ %.2f%n", totalFolha);
        System.out.println("========================================");

        // ✅ Apenas opção de retornar ao menu
        System.out.println("\n========================================");
        System.out.println("  Pressione Enter para voltar ao menu...");
        System.out.println("========================================");
        scanner.nextLine();
        System.out.println("\nRetornando ao menu principal...");
    }
}