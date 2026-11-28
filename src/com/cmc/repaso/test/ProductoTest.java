
		    package com.cmc.repaso.test;

		    import com.cmc.repaso.entidades.Producto;

		    public class ProductoTest {

		        public static void main(String[] args) {
		            Producto p = new Producto("Café molido", 10);

		            p.setPrecio(-8);
		            System.out.println("Precio corregido: " + p.getPrecio());

		            System.out.println("Precio con 20% de descuento: " + p.calcularPrecioPromo(20));
		        }
		    }

