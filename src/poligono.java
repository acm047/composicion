
import java.util.ArrayList;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author APRENDIZ SENA
 */
public class poligono {
    String nombre;
    ArrayList<punto> puntos = new ArrayList<>();
    public poligono(String nombre){
        this.nombre = nombre;
    }
    void agregar(punto p){
        puntos.add(p);
    }
    void mostrar(){
        System.out.println(nombre);
        for(punto p : puntos){
            System.out.println("(" + p.x + "," + p.y + ")");
        }
    }
}
