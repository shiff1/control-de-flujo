

package com.cmc.repaso.test;

import com.cmc.repaso.entidades.Valiacion;

public class ValiacionTest {

    public static void main(String[] args) {
        Valiacion v = new Valiacion();
        System.out.println("Monto 50: " + v.validarMonto(50));
        System.out.println("Monto 0: " + v.validarMonto(0));
        System.out.println("Monto -20: " + v.validarMonto(-20));
    }
}

