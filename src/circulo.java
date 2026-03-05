/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author APRENDIZ SENA
 */
public class circulo {
   punto centro;
    int radio;
    public circulo(int x, int y, int radio){
        centro = new punto(x,y);
        this.radio = radio;
    }
    void imprimir(){
        System.out.println("Centro: (" + centro.x + "," + centro.y + ")");
        System.out.println("Radio: " + radio);
    }
}