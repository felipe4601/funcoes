import java.util.Arrays;
import java.util.Scanner;

public class Main {
    // Método que da bom dia
    // Função exercício 1
    public static void mostrarMensagem(){
        System.out.println("Bem-vindo(a) ao programa!");
    }
    // Função exercício 2
    public static void mostrarDobro(int num){
        System.out.println(num * 2);
    }
    // Função exercício 3
    public static int dividir(int num1, int num2){
        return num1 / num2;

    }
    // Função exercício 4
    public static void celsiusParaFahrenheit(double celsius){
        System.out.println(celsius * 1.8 + 32 + "°F");
    }

    // Função exercício 5
    public static double calcularAreaRetangulo(double num1, double num2){
        return num1 * num2;
    }
    // Função exercício 6

    public static boolean ehPar(int num){
        return num % 2 == 0;
    }
    // Função exercício 7
    public static double media (int num1, int num2, double num3){
        return (double)num1 + num2 + num3 / 3;
    }
    // Função exercício 8
    public static void linha(){
        System.out.println("------------------------------");
    }
    // Função exercício 9
    public static boolean ehMultiploDeTres(int num){
            return num % 3 == 0;
    }
    // Função exercício 10
    public static int somarArray(int [] array){
        int soma = 0;
        for(int i = 0; i < array.length; i++){
            soma = array[i] + soma;
        }
        return soma;
    }

    // Função exercício 11
    public static boolean ehPalindromo(String palavra){
        char[] vetorPalavra = palavra.toCharArray();
        int tamPalavra = vetorPalavra.length;
        // palavra invertida
        String [] vetorPalavraInvertida = new String[tamPalavra];
        for(int i = tamPalavra-1; i == 0; i--){
            vetorPalavraInvertida[i] = String.valueOf(vetorPalavra[i]);
        }
        String palavraInvertida = Arrays.toString(vetorPalavraInvertida);
        return  palavraInvertida.equals(palavra);
    }

    // Função exercício 12

    public static void main(String[] args) {
        // Usando a função:
        Scanner entrada = new Scanner(System.in);
        int decisao;
        do{
            System.out.println("LISTA DE EXERCÍCIOS");
            System.out.println("1. Exibir uma mensagem de boas-vindas");
            System.out.println("2. Mostrar o dobro de um número");
            System.out.println("3. Retornar a divisão de dois números inteiros");
            System.out.println("4. Converter Celsius para Fahrenheit");
            System.out.println("5. Calcular Área de um retângulo");
            System.out.println("6. Verificar se um número é par");
            System.out.println("7. Calcular média de três notas");
            System.out.println("8. Mostrar uma linha decorativa");
            System.out.println("9. Verificar se um número é múltiplo de 3");
            System.out.println("10. Somar elementos de um array");
            System.out.println("11. Verificar se uma palavra é palíndromo");
            System.out.println("12. Gerar um array com números primos");
            System.out.println("13. Calcular fatorial com recursão");
            System.out.println("14. Filtrar números positivos em um array");
            System.out.println("15. Sair");
            decisao = entrada.nextInt();
            entrada.nextLine();
            switch (decisao){
                case 11:
                    System.out.println("Digite uma palavra:");
                    String palavra = entrada.nextLine();
                    boolean  resultado =  ehPalindromo(palavra);
                    System.out.println(resultado);
                    break;
            }

        }while(decisao!=15);
    }
}