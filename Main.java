import java.util.Scanner;

public class Main {

    // Area del circulo
    public static double calcularAreaCirculo(double radio) {
        return Math.PI * (radio * radio);
    }

    // Area del triangulo
    public static double calcularAreaTriangulo(double base, double altura) {
        return (base * altura) / 2;
    }

    // Area del rectangulo
    public static double calcularAreaRectangulo(double base, double altura) {
        return base * altura;
    }

    // Area del cuadrado
    public static double calcularAreaCuadrado(double lado) {
        return lado * lado;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Circulo
        System.out.print("Ingresa el radio del circulo: ");
        double radio = sc.nextDouble();

        double areaCir = calcularAreaCirculo(radio);

        System.out.println("El area del circulo es: " + areaCir);


        // Triangulo
        System.out.println("Ingresa la base del triangulo: ");
        double baseTri = sc.nextDouble();

        System.out.println("Ingresa la altura del triangulo: ");
        double alturaTri = sc.nextDouble();

        double areaTriangulo = calcularAreaTriangulo(baseTri, alturaTri);

        System.out.println("El area del triangulo es: " + areaTriangulo);


        // Rectangulo
        System.out.println("Ingresa la base del rectangulo: ");
        double baseRec = sc.nextDouble();

        System.out.print("Ingresa la altura del rectangulo: ");
        double alturaRec = sc.nextDouble();

        double areaRec = calcularAreaRectangulo(baseRec, alturaRec);

        System.out.println("El area del rectangulo es: " + areaRec);


        // Cuadrado
        System.out.println("Ingresa el lado del cuadrado: ");
        double lado = sc.nextDouble();

        double areaCuadrado = calcularAreaCuadrado(lado);

        System.out.println("el area del cuadrado es: " + areaCuadrado);
    }
}