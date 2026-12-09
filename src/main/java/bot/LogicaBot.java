package bot;
import java.util.Locale;
public class LogicaBot {
    private String[] nombres = new String[30];
    private double[] precios = new double[30];
    private int[] cantidades = new int[30];
    private int contador = 0;
    private String estado = "inactivo";
    private String nombre;
    private double precio;
    private int posicion;
    
    public String responder(String mensaje) {
         String texto = mensaje.trim();
        String opcion = texto.toLowerCase();
        if (texto.isEmpty()) {
            return "Escribe un mensaje.";
        }
        if (opcion.equals("cancelar")) {
            estado = "menu";
            return "Operacion cancelada.\n\n" + menu();
        }
        if (estado.equals("inactivo")) {
            if (opcion.equals("hola")) {
                estado = "menu";
                return "¡Hola! Bienvenido al inventario.\n\n" + menu();
            } else {
                return "El bot esta inactivo. Escribe hola para comenzar.";
            }
        }
        if (opcion.equals("hola") || opcion.equals("menu")) {
            estado = "menu";
            return menu();
        }
        switch (estado) {
            case "menu":
                switch (opcion) {
                    case "1":
                        if (contador == 30) {
                            return "El inventario esta lleno.";
                        }
                        estado = "nombre";
                        return "Escribe el nombre del producto:";
                    case "2":
                        return mostrarInventario();
                    case "3":
                        estado = "buscar";
                        return "Escribe el nombre del producto que deseas buscar:";
                    case "4":
                        estado = "vender";
                        return "Escribe el nombre del producto que deseas vender:";
                    case "5":
                        return reporte();
                    case "6":
                        estado = "inactivo";
                        return "Gracias por utilizar el inventario. Hasta pronto.";
                    default:
                        return "Opcion no valida.\n\n" + menu();
                }
            case "nombre":
                nombre = texto;
                estado = "precio";
                return "Escribe el precio del producto:";
            case "precio":
                try {
                    precio = Double.parseDouble(texto.replace(",", "."));
                    if (precio <= 0) {
                        return "El precio debe ser mayor que 0. Intentalo nuevamente:";
                    }
                    estado = "cantidad";
                    return "Escribe la cantidad de productos:";
                } catch (NumberFormatException e) {
                    return "Precio no valido. Escribe un numero:";
                }
            case "cantidad":

                try {
                    int cantidad = Integer.parseInt(texto);
                    if (cantidad < 0) {
                        return "La cantidad no puede ser negativa. Intentalo nuevamente:";
                    }
                    nombres[contador] = nombre;
                    precios[contador] = precio;
                    cantidades[contador] = cantidad;

                    contador++;
                    estado = "menu";
                    return "Producto agregado correctamente.\n\n" + menu();
                } catch (NumberFormatException e) {
                    return "Cantidad no valida. Escribe un numero entero:";
                }
            case "buscar":
                posicion = buscarProducto(texto);
                estado = "menu";
                if (posicion == -1) {
                    return "El producto no esta registrado.\n\n" + menu();
                }
                return "Producto encontrado:\n" +
                       "Nombre: " + nombres[posicion] +
                       "\nPrecio: $" + dinero(precios[posicion]) +
                       "\nCantidad: " + cantidades[posicion] +
                       "\n\n" + menu();
            case "vender":
                posicion = buscarProducto(texto);
                if (posicion == -1) {
                    estado = "menu";
                    return "El producto no esta registrado.\n\n" + menu();
                }
                estado = "cantidadVenta";
                return "¿Cuantas piezas deseas vender?";
            case "cantidadVenta":

                try {
                    int cantidad = Integer.parseInt(texto);

                    if (cantidad <= 0) {
                        return "La cantidad debe ser mayor que 0:";
                    }
                    if (cantidad > cantidades[posicion]) {
                        estado = "menu";
                        return "No hay suficientes piezas. Solo quedan " +
                               cantidades[posicion] +
                               ". No se realizo la venta.\n\n" + menu();
                    }
                    cantidades[posicion] -= cantidad;
                    estado = "menu";
                    return "Venta realizada correctamente.\n" +
                           "Piezas restantes: " + cantidades[posicion] +
                           "\n\n" + menu();
                } catch (NumberFormatException e) {
                    return "Cantidad no valida. Escribe un numero entero:";
                }
        }
        return menu();
    }
    private String menu() {
        return "Menu Inventario\n" +
               "1. Agregar producto\n" +
               "2. Mostrar inventario\n" +
               "3. Buscar producto\n" +
               "4. Vender\n" +
               "5. Reporte\n" +
               "6. Salir\n\n" +
               "Escribe una opcion:";
    }
    private int buscarProducto(String nombre) {
        for (int i = 0; i < contador; i++) {
            if (nombres[i].equalsIgnoreCase(nombre.trim())) {
                return i;
            }
        }
        return -1;
    }
    private String mostrarInventario() {
        if (contador == 0) {
            return "El inventario esta vacio.\n\n" + menu();
        }
        StringBuilder respuesta = new StringBuilder();
        respuesta.append("Inventario\n");
        for (int i = 0; i < contador; i++) {
            respuesta.append("\n").append(i + 1).append(". ");
            respuesta.append(nombres[i]);
            respuesta.append("\nPrecio: $").append(dinero(precios[i]));
            respuesta.append("\nCantidad: ").append(cantidades[i]);
            respuesta.append("\n");
        }
        respuesta.append("\n").append(menu());
        return respuesta.toString();
    }
    private String reporte() {
        if (contador == 0) {
            return "No hay productos para generar el reporte.\n\n" + menu();
        }
        double total = 0;
        int caro = 0;
        for (int i = 0; i < contador; i++) {
            total += precios[i] * cantidades[i];
            if (precios[i] > precios[caro]) {
                caro = i;
            }
        }
        return "REPORTE\n" +
               "Valor total del inventario: $" + dinero(total) +
               "\nProducto mas caro: " + nombres[caro] +
               "\nPrecio: $" + dinero(precios[caro]) +
               "\n\n" + menu();
    }
    private String dinero(double cantidad) {
        return String.format(Locale.US, "%.2f", cantidad);
    }
}
    }
}
