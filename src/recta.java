/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author APRENDIZ SENA
 */
public class recta {
punto p1;
    punto p2;
    public recta(punto p1, punto p2){
        this.p1 = p1;
        this.p2 = p2;
    }
    double pendiente(){

        return (double)(p2.y - p1.y) / (p2.x - p1.x);
    }
    double longitud(){
        double dx = p2.x - p1.x;
        double dy = p2.y - p1.y;
        return Math.sqrt(dx*dx + dy*dy);
    }
}
