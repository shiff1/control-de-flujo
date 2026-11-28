
package com.cmc.repaso.test;

import com.cmc.repaso.entidades.Item;

public class ItemTest {

    public static void main(String[] args) {
        Item item = new Item();
        item.setNombre("Laptop");
        item.setProductosActuales(20);
        item.imprimir();

        item.vender(5);
        System.out.println("--- Despues de vender 5 ---");
        item.imprimir();

        item.devolver(2);
        System.out.println("--- Despues de devolver 2 ---");
        item.imprimir();
    }
}
