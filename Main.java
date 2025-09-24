package com.facultad.actividad1LOMBOK;

public class Main {
    public static void main(String[] args) {
        Persona p1 = new Persona();
        Persona p2 = new Persona("Raul", 40);
        Persona p3 = new Persona("Fernando",55);
        Persona p4 = new Persona();

        System.out.println(p1.getNombre());
        System.out.println(p2.getNombre());
        System.out.println(p3.getNombre());
        System.out.println(p4.getNombre());

        p1.setNombre("Martiniano");
        p2.setNombre("Kiki");

        System.out.println("-----------------");
        System.out.println("LUEGO DE USAR SET");
        System.out.println("-----------------");

        System.out.println(p1.getNombre());
        System.out.println(p2.getNombre());
        System.out.println(p3.getNombre());
        System.out.println(p4.getNombre());

    }
}
