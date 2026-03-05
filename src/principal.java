/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author APRENDIZ SENA
 */
public class principal {
  public static void main(String[] args) {
        circulo c = new circulo(2,3,5);
        c.imprimir();
        punto a = new punto(1,2);
        punto b = new punto(4,6);
        recta r = new recta(a,b);
        System.out.println("Pendiente: " + r.pendiente());
        System.out.println("Longitud: " + r.longitud());
        poligono p = new poligono("Triangulo");
        p.agregar(new punto(0,0));
        p.agregar(new punto(4,0));
        p.agregar(new punto(2,3));
        p.mostrar();
    }
}
