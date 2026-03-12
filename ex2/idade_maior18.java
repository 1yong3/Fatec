    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int idade;
        int contador = 0;

        for(int i = 1; i <= 10; i++){

            System.out.print("digite a idade da pessoa " + i + ": ");
            idade = input.nextInt();

            if(idade >= 18){
                contador++;
            }
        }
        System.out.println("quantidade de pessoas maiores ou iguais a 18 anos: " + contador);

        input.close();
    }
