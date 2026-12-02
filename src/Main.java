import java.util.Scanner;

public class Main {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int opMenu;
        do {
            System.out.println("== Controle Financeiro ==");
            System.out.println("1 - Cadastrar Receita ");
            System.out.println("2 - Cadastrar Despesa ");
            System.out.println("3 - Lista Movimentações ");
            System.out.println("4 - Consutar Saldo ");
            System.out.println("5 - Excluir Movementação ");
            System.out.println("6 - Sair ");
            System.out.println("Escolha uma opção");
            opMenu = sc.nextInt();
            switch (opMenu) {
                case 1:
                    break;
                case 2:
                    break;
                case 3:
                    break;
                case 4:
                    break;
                case 5:
                    break;
                case 6:
                    System.out.println("Saindo ...");
                default:
                    System.out.println("Opção invalida");
                    break;
            }
        }   while (opMenu != 6);

    }
}
