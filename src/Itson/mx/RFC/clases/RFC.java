/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Itson.mx.RFC.clases;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author torre
 */
public class RFC {

    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        ArrayList<Character> listaPaterno = new ArrayList<>();
        ArrayList<Character> listaMaterno = new ArrayList<>();
        ArrayList<Character> listaNombre = new ArrayList<>();
        ArrayList<Character> listaDecada = new ArrayList<>();
        ArrayList<Character> listaMes = new ArrayList<>();
        ArrayList<Character> listaDia = new ArrayList<>();
        
        System.out.println("Ingrese el apellido Paterno: "); String apellidoPaterno = scanner.next();
        System.out.println("Ingrese el apellido Materno: "); String apellidoMaterno = scanner.next();
        System.out.println("Ingrese el Nombre: "); String nombre = scanner.next();
        System.out.println("Ingrese el año de nacimiento: "); int decada = scanner.nextInt();
        System.out.println("Ingrese el mes de nacimiento: "); int mes = scanner.nextInt();
        System.out.println("Ingrese el dia de nacimiento: "); int dia = scanner.nextInt();
         
        if (decada >2025 || decada < 1900){System.out.println("el año: " + decada + " no es posible de seleccionar");}
        if (mes >12){System.out.println("el mes: " + mes + " no es posible de seleccionar");}
        if (dia >31){System.out.println("el año: " + dia + " no es posible de seleccionar");}
        
        String decadaStr = String.valueOf(decada);
        String mesStr = String.format("%02d", mes);
        String diaStr = String.format("%02d",dia);
        
        for (int i = 0; i < apellidoPaterno.length(); i++) {
            listaPaterno.add(apellidoPaterno.charAt(i)); }  
        for (int i = 0; i < apellidoMaterno.length(); i++) {
            listaMaterno.add(apellidoMaterno.charAt(i)); } 
        for (int i = 0; i < nombre.length(); i++) {
            listaNombre.add(nombre.charAt(i)); } 
        for (int i = 0; i < decadaStr.length(); i++) {
            listaDecada.add(decadaStr.charAt(i)); } 
        for (int i = 0; i < mesStr.length(); i++) {
            listaMes.add(mesStr.charAt(i)); } 
        for (int i = 0; i < diaStr.length(); i++) {
            listaDia.add(diaStr.charAt(i)); } 
        
        ArrayList<Character> listaRFC = new ArrayList<>();
        listaRFC.add(listaPaterno.get(0));
        listaRFC.add(listaPaterno.get(1));
        listaRFC.add(listaMaterno.get(0));
        listaRFC.add(listaNombre.get(0));
        listaRFC.add(listaDecada.get(2));
        listaRFC.add(listaDecada.get(3));
        listaRFC.add(listaMes.get(0));
        listaRFC.add(listaMes.get(1));
        listaRFC.add(listaDia.get(0));
        listaRFC.add(listaDia.get(1));
        
        System.out.println("Apellido Paterno: "+listaPaterno);
        System.out.println("Apellido Materno: "+listaMaterno);
        System.out.println("Nombre: "+listaNombre);
        System.out.println("Año de nacimiento: "+listaDecada);
        System.out.println("Mes de nacimiento: "+listaMes);
        System.out.println("Dia de nacimiento: "+listaDia);
        
        System.out.println("\n" + "RFC: "+listaRFC);
        
        
    }
    
}
