

package com.cmc.repaso.test;

import com.cmc.repaso.entidades.Estudiante;

public class EstudianteTest {

    public static void main(String[] args) {
        Estudiante e = new Estudiante("Shirley");
        e.calificar(7.5);
        System.out.println(e.getNombre() + " - nota: " + e.getNota() + " - resultado: " + e.getResultado());

        e.calificar(9);
        System.out.println(e.getNombre() + " - nota: " + e.getNota() + " - resultado: " + e.getResultado());
    }
}

