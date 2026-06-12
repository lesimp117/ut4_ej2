import java.util.Scanner;

public class datos {

    public static Piramide solicitarDatos() {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Ingrese el lado de la base ");
        double ladoBase = teclado.nextDouble();

        System.out.print("Ingrese la altura ");
        double altura = teclado.nextDouble();

        return new Piramide(ladoBase, altura);
    }
    public static void main(String[] args) {

        Piramide piramide = solicitarDatos();
        System.out.println("Lado de la base: " + piramide.getLadoBase());
        System.out.println("Altura: " + piramide.getAltura());
        System.out.println("Área de la base: " + piramide.calcularAreaBase());
        System.out.println("Volumen: " + piramide.calcularVolumen());

    }
}