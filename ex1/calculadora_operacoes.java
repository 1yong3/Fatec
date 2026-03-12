import java.util.Scanner;

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        int opcao;
        double num1, num2;

        System.out.println("===== MENU DE OPÇÕES =====");
        System.out.println("1. somar dois numeros");
        System.out.println("2. subtrair dois numeros");
        System.out.println("3. multiplicar dois numeros");
        System.out.println("4. dividir dois numeros");
        System.out.println("5. raiz quadrada de um numero");
        System.out.print("Digite a opção desejada: ");

        opcao = input.nextInt();
        switch(opcao) {
            case 1:
                System.out.print("digite o primeiro número: ");
                num1 = input.nextDouble();
                System.out.print("digite o segundo número: ");
                num2 = input.nextDouble();
                System.out.println("Resultado: " + (num1 + num2));
                break;

            case 2:
                System.out.print("digite o primeiro número: ");
                num1 = input.nextDouble();
                System.out.print("digite o segundo número: ");
                num2 = input.nextDouble();
                System.out.println("Resultado: " + (num1 - num2));
                break;

            case 3:
                System.out.print("digite o primeiro número: ");
                num1 = input.nextDouble();
                System.out.print("digite o segundo número: ");
                num2 = input.nextDouble();
                System.out.println("Resultado: " + (num1 * num2));
                break;

            case 4:
                System.out.print("digite o primeiro número: ");
                num1 = input.nextDouble();
                System.out.print("digite o segundo número: ");
                num2 = input.nextDouble();

                if(num2 != 0) {
                    System.out.println("Resultado: " + (num1 / num2));
                } else {
                    System.out.println("Erro: divisão por zero!");
                }
                break;

            case 5:
                System.out.print("Digite um número: ");
                num1 = input.nextDouble();

                if(num1 >= 0) {
                    System.out.println("Resultado: " + Math.sqrt(num1));
                } else {
                    System.out.println("Erro: não existe raiz quadrada real de número negativo.");
                }
                break;

            default:
                System.out.println("Opção inválida!");
        }

        input.close();
    }
