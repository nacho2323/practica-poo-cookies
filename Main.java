import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        // Arreglo de objetos con el nuevo tema
        CookieNY[] inventario = {
                new CookieNY("Chispas de Chocolate", "Clasica", 1500.00, 24),
                new CookieNY("Red Velvet", "Rellena", 2000.00, 12),
                new CookieNY("Doble Chocolate", "Especial", 1800.00, 15)
        };

        int opcionPrincipal;

        do {
            System.out.println("\n==================================");
            System.out.println("GESTOR DE EMPRENDIMIENTO DE COOKIES");
            System.out.println("==================================");
            System.out.println("1. Mostrar inventario completo");
            System.out.println("2. Registrar una venta");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opcion: ");

            opcionPrincipal = entrada.nextInt();

            switch (opcionPrincipal) {
                case 1:
                    System.out.println("\n--- INVENTARIO ACTUAL ---");
                    for (int i = 0; i < inventario.length; i++) {
                        System.out.print((i + 1) + ". ");
                        inventario[i].mostrarDetalles();
                    }
                    break;

                case 2:
                    System.out.println("\n--- REGISTRAR VENTA ---");
                    for (int i = 0; i < inventario.length; i++) {
                        System.out.println((i + 1) + ". " + inventario[i].getSabor() +
                                " (" + inventario[i].getTipo() + ") - Stock: " +
                                inventario[i].getStock() + " un.");
                    }
                    System.out.println("0. Cancelar y volver al menu");
                    System.out.print("\nSeleccione el numero de cookie a vender: ");

                    int opcionCookie = entrada.nextInt();

                    if (opcionCookie == 0) {
                        System.out.println("Operacion cancelada.");
                        break;
                    }

                    int indice = opcionCookie - 1;

                    if (indice >= 0 && indice < inventario.length) {
                        System.out.print("Ingrese la cantidad a vender: ");
                        int cantidad = entrada.nextInt();

                        System.out.print("Confirma la venta de " + cantidad + " unidad(es) de " +
                                inventario[indice].getSabor() + "? (1 = Si, 2 = No): ");
                        int confirmacion = entrada.nextInt();

                        if (confirmacion == 1) {
                            boolean exito = inventario[indice].vender(cantidad);

                            if (exito) {
                                double total = inventario[indice].getPrecio() * cantidad;
                                System.out.println("Venta realizada con exito. Total a cobrar: $" + total);
                            } else {
                                System.out.println("Error: No hay suficiente stock. Stock actual: " +
                                        inventario[indice].getStock());
                            }
                        } else {
                            System.out.println("Venta cancelada por el usuario.");
                        }
                    } else {
                        System.out.println("Opcion no valida.");
                    }
                    break;

                case 3:
                    System.out.println("\nCerrando el sistema...");
                    break;

                default:
                    System.out.println("\nOpcion no reconocida. Intente nuevamente.");
            }

        } while (opcionPrincipal != 3);

        entrada.close();
    }
}

class CookieNY {
    // Atributos privados (Encapsulamiento)
    private String sabor;
    private String tipo;
    private double precio;
    private int stock;

    // Constructor principal
    public CookieNY(String sabor, String tipo, double precio, int stock) {
        this.sabor = sabor;
        this.tipo = tipo;
        this.precio = precio;
        this.stock = stock;
    }

    // Constructor sobrecargado (por si se quiere instanciar una cookie con precio y stock por defecto)
    public CookieNY(String sabor, String tipo) {
        this.sabor = sabor;
        this.tipo = tipo;
        this.precio = 1200.00;
        this.stock = 10;
    }

    // Método para mostrar información
    public void mostrarDetalles() {
        System.out.println("Sabor: " + sabor + " | Tipo: " + tipo + " | Precio: $" + precio + " | Stock: " + stock + " un.");
    }

    // Método para vender (reduce el stock)
    public boolean vender(int cantidad) {
        if (cantidad > 0 && cantidad <= this.stock) {
            this.stock -= cantidad;
            return true;
        }
        return false;
    }

    // Método sobrecargado para vender solo 1 unidad por defecto
    public boolean vender() {
        return vender(1);
    }

    // Getters
    public double getPrecio() { return this.precio; }
    public String getSabor() { return this.sabor; }
    public String getTipo() { return this.tipo; }
    public int getStock() { return this.stock; }
}