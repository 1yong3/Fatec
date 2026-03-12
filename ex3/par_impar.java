import java.util.Scanner;

class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        int[] numeros = new int[10];

        int pares = 0;
        int impares = 0;

        for(int i = 0; i < 10; i++){
              System.out.print("Digite um número [" + i + "]: ");
            numeros[i] = input.nextInt();
        }

        System.out.println("Números pares:");

        for(int i = 0; i < 10; i++){
            if(numeros[i] % 2 == 0){
                System.out.println(numeros[i]);
                pares++;
            }
        }

        System.out.println("Quantidade de pares: " + pares);

        System.out.println("Números ímpares:");

        for(int i = 0; i < 10; i++){
            if(numeros[i] % 2 != 0){
                System.out.println(numeros[i]);
                impares++;
            }
        }

        System.out.println("Quantidade de ímpares: " + impares);

        input.close();
    }
}