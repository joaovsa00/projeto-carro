import br.com.dio.model.Carro;
import br.com.dio.model.MenuOption;

import java.util.Scanner;

public class Main {
    static Scanner scanner = new Scanner(System.in);
    static Carro car = new Carro();

    public static void main(String[] args) {

        while(true){
            System.out.println("----------MENU----------");
            System.out.println("O que deseja fazer?");
            System.out.println("------------------------");
            System.out.println("1 - Ligar o carro");
            System.out.println("2 - Desligar o carro");
            System.out.println("3 - Acelerar");
            System.out.println("4 - Diminuir velocidade");
            System.out.println("5 - Virar para esquerda/direita");
            System.out.println("6 - Verificar velocidade");
            System.out.println("7 - Trocar a marcha");
            System.out.println("0 - Sair");
            System.out.println("------------------------");
            int input = scanner.nextInt();
            MenuOption selectMenu;
            try{
                selectMenu = MenuOption.values()[input];
            }catch (Exception e){
                System.out.println("Opção inválida, escolha uma opção válida");
                continue;
            }
            switch (selectMenu){
                case MenuOption.SAIR -> System.exit(0);
                case MenuOption.LIGARCARRO -> car.ligarCarro();
                case MenuOption.DESLIGARCARRO -> car.desligarCarro();
                case MenuOption.ACELERARCARRO -> car.acelerar();
                case MenuOption.DESACELERARCARRO -> car.desacelerar();
                case MenuOption.VIRARCARRO -> virarCarro();
                case MenuOption.VERIFICARVELOCIDADE -> System.out.printf("A velocidade do carro é de %s KM/h\n",car.getVelocidade());
                case MenuOption.TROCARMARCHA -> trocarMarcha();
            }
        }
    }

    private static void trocarMarcha() {
        while(true) {
            System.out.println("Você quer subir ou descer marcha?");
            System.out.println("1 - Subir");
            System.out.println("2 - Descer");
            int instrucao = scanner.nextInt();
            if (instrucao != 1 && instrucao != 2) {
                System.out.println("Opção inválida, escolha uma opção válida");
            } else {
                car.trocarMarcha(instrucao);
                break;
            }
        }
    }

    private static void virarCarro() {
        while(true) {
            System.out.println("Qual direção você deseja virar?");
            System.out.println("1 - Esquerda");
            System.out.println("2 - Direita");
            int direcao = scanner.nextInt();
            if (direcao != 1 && direcao != 2) {
                System.out.println("Opção inválida, escolha uma opção válida");
            } else {
                car.virar(direcao);
                break;
            }
        }
    }
}
