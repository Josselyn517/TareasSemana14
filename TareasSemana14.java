/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tareassemana14;

public class TareasSemana14 {

   public static double calcularPromedio(double nota1, double nota2, double nota3) {
        double promedio = (nota1 + nota2 + nota3) / 3;
        return promedio;
    }

    public static void main(String[] args) {

        double nota1 = 8;
        double nota2 = 9;
        double nota3 = 10;

        double resultado = calcularPromedio(nota1, nota2, nota3);

        System.out.println("El promedio es: " + resultado);
    }
}
