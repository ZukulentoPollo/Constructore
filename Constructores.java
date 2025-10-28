/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.espe.software.ejemplo.constructores;

/**
 *
 * @author labesp
 */
public class Constructores {

    public static void main(String[] args) {
        Empleado emp=new Empleado("Jose Luis");
        System.out.println(emp.getNombre());
        
        
        
        
        //Rectangulo
        Rectangulo rec=new Rectangulo(10,20);
        System.out.println(rec.getAltura()* rec.getAncho());
        
        Rectangulo aqr=new Rectangulo(20);
        System.out.println(aqr.getAncho()*aqr.getAltura());
        
        
        
        //Vehiculo
        Vehiculo auto = new Vehiculo();
        System.out.println(auto.getClass());
        Vehiculo auto1=new Vehiculo("Mazda");
        System.out.println(auto1.getMarca());
    }
    //Estufiante
    Estudiante estu1=new Estudiante("Juanito");
    Estudiante estu2=new Estudiante(estu1);
    System.out.println(estul.getNombre());
     System.out.println(estu2.getNombre());
}
