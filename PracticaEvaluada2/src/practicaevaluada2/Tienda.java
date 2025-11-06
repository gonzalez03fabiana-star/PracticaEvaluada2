/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practicaevaluada2;

import javax.swing.JOptionPane;

/**
 *
 * @author gonza
 */
public class Tienda {

    private String[] productos;
    private int[][] ventas;
    private int cantidadProductos;

    public Tienda(String[] productos, int[][] ventas, int cantidadProductos) {
        ventas = new int[7][cantidadProductos];
        productos = new String[cantidadProductos];
        this.productos = productos;
        this.ventas = ventas;
        this.cantidadProductos = cantidadProductos;
    }

    Tienda() {
    }

    public String[] getProductos() {
        return productos;
    }

    public void setProductos(String[] productos) {
        this.productos = productos;
    }

    public int[][] getVentas() {
        return ventas;
    }

    public void setVentas(int[][] ventas) {
        this.ventas = ventas;
    }

    public int getCantidadProductos() {
        return cantidadProductos;
    }

    public void setCantidadProductos(int cantidadProductos) {
        this.cantidadProductos = cantidadProductos;
    }

    /**
     * Metodo para solicitar los productos al usuario
     */
    public void solicitarProducto() {
        cantidadProductos = Integer.parseInt(JOptionPane.showInputDialog("Indique la cantidad de productos:"));
        productos = new String[cantidadProductos];
        for (int i = 0; i < cantidadProductos; i++) {
            productos[i] = JOptionPane.showInputDialog("Indique el nombre del producto" + i + 1);

        }
        int ventas[][] = new int[7][cantidadProductos];

    }

    /**
     * Metodo para generar valores aleatorios
     */
    public void ventasGeneradas() {
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < cantidadProductos; j++) {
                ventas[i][j] = (int)(Math.random() * 10);;

            }

        }            

    }
/**
 * Calcula y muestra el total de las ventas por producto
 */
    public void totalVentas() {
        String salida = "Total de ventas por producto";
        for (int j = 0; j < cantidadProductos; j++) {
            int total = 0;
            for (int i = 0; i < 7; i++) {
                total += ventas[i][j];
            }
            salida += productos[j] + ": " + total + "\n";
        }
        JOptionPane.showMessageDialog(null, salida);
   
    }
    
    /** 
     * Calcula el dia con mayor ventas
     */
    
     private void diaMayorVenta() {
        String[] dias = {"Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"};
        int diaMayor = 0;
        int maxTotal = 0;

        for (int i = 0; i < 7; i++) {
            int sumaDia = 0;
            for (int j = 0; j < cantidadProductos; j++) {
                sumaDia += ventas[i][j];
            }
            if (sumaDia > maxTotal) {
                maxTotal = sumaDia;
                diaMayor = i;
        }
       }
       JOptionPane.showMessageDialog(null, "El día con mayores ventas fue " + dias[diaMayor] +" con un total de " + maxTotal + " ventas.");
     
     }
     
     private void productoMasVendido() {
        int productoMax = 0;
        int maxVentas = 0;

        for (int j = 0; j < cantidadProductos; j++) {
            int total = 0;
            for (int i = 0; i < 7; i++) {
                total += ventas[i][j];
            }
            if (total > maxVentas) {
                maxVentas = total;
                productoMax = j;
            }
        }
     }
     
     private void matriz() {
        String[] dias = {"Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"};
        String salida = "MATRIZ DE VENTAS SEMANALES\n\nDía\t";

        for (int i = 0; i < cantidadProductos; i++) {
            salida += productos[i] + "\t";
        }
        salida += "\n";

        for (int i = 0; i < 7; i++) {
            salida += dias[i] + "\t";
            for (int j = 0; j < cantidadProductos; j++) {
                salida += ventas[i][j] + "\t";
            }
            salida += "\n";
        }

        JOptionPane.showMessageDialog(null, salida);
    }
     
     public void iniciar() {
        solicitarProducto();
        ventasGeneradas();
        matriz();
        totalVentas();
        diaMayorVenta();
        productoMasVendido();
    }
}
