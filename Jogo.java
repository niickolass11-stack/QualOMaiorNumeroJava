import java.util.Scanner;


public class Jogo {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Escolha um numero: ");

        int num1 = scanner.nextInt();

        System.out.println("Escolha outro numero: ");

        int num2 = scanner.nextInt();

        System.out.println("Escolha outro número: ");

        int num3 = scanner.nextInt();

        System.out.println("O maior numero escolhido foi " + maiorNumero(num1, num2, num3));

        scanner.close();
        

    }
    
    public static int maiorNumero (int x, int y, int z){

        int[] numerosEscolhidos = {x, y, z};

        int maior = numerosEscolhidos[0];

        for(int i = 0; i < numerosEscolhidos.length; i++){

            for(int j = 0; j < numerosEscolhidos.length; j++){

                if(numerosEscolhidos[j] > numerosEscolhidos[i]){

                    maior = numerosEscolhidos[j];

                }
            }
        }
    
        return maior;
    
    }
}
