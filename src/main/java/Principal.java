




public class Principal {

    public static void main(String[] args) {
        int contador = 0;

        for (int i = 1; i <= 5; i++) {
            contador += i;
            System.out.println("Somando: " + i);
        }

        System.out.println("Resultado final: " + contador);
    }
}