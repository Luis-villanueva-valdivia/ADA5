/**
 * Gestiona las reglas de negocio basicas de un inventario: el calculo del precio
 * final de venta, la verificacion de existencias y la generacion de codigos de lote.
 *
 * <p>Esta clase no guarda estado; cada metodo recibe todos los datos que necesita,
 * por lo que una misma instancia puede reutilizarse sin efectos secundarios.</p>
 *
 * @author Luis Adrian Villanueva Valdivia
 * @version 1.1
 */
public class GestorInventario {

    /**
     * Crea un gestor de inventario. No requiere configuracion porque la clase
     * no guarda estado.
     */
    public GestorInventario() {
    }

    /**
     * Calcula el precio que paga el cliente despues de aplicar los descuentos.
     *
     * <p>Primero se aplica el descuento por porcentaje sobre el precio base. Si el
     * cliente es frecuente, se le aplica un 5% adicional sobre el monto ya
     * descontado (no sobre el precio base), por lo que los descuentos no se suman
     * directamente. El porcentaje debe estar entre 0 y 100 para evitar que el
     * precio aumente o que quede negativo.</p>
     *
     * @param precioBase          precio original del producto; debe ser mayor o igual a 0
     * @param porcentajeDescuento descuento a aplicar, expresado de 0 a 100
     * @param esClienteFrecuente  {@code true} si el cliente tiene derecho al 5% adicional
     * @return el precio final a cobrar, siempre entre 0 y {@code precioBase}
     * @throws IllegalArgumentException si {@code precioBase} es negativo o si
     *                                  {@code porcentajeDescuento} es menor a 0 o mayor a 100
     */
    public double calcularPrecioFinal(double precioBase, double porcentajeDescuento, boolean esClienteFrecuente) {
        if (precioBase < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }
        if (porcentajeDescuento < 0 || porcentajeDescuento > 100) {
            throw new IllegalArgumentException("El descuento debe estar entre 0 y 100");
        }
        double descuento = precioBase * (porcentajeDescuento / 100);
        double total = precioBase - descuento;

        if (esClienteFrecuente) {
            total = total - (total * 0.05);
        }
        return total;
    }

    /**
     * Indica si las existencias alcanzan para surtir un pedido.
     *
     * <p>Un pedido se puede surtir cuando el stock es mayor <b>o igual</b> a la
     * cantidad solicitada, ya que vender exactamente lo que hay en almacen es valido.
     * Un stock negativo o una cantidad menor o igual a 0 se consideran datos
     * invalidos y el pedido no se surte.</p>
     *
     * @param stockActual        unidades disponibles en almacen
     * @param cantidadSolicitada unidades que pide el cliente; debe ser mayor a 0
     * @return {@code true} si hay unidades suficientes para el pedido;
     *         {@code false} si no alcanzan o si alguno de los datos es invalido
     */
    public boolean hayStockSuficiente(int stockActual, int cantidadSolicitada) {
        if (stockActual < 0 || cantidadSolicitada <= 0) {
            return false;
        }
        return stockActual >= cantidadSolicitada;
    }

    /**
     * Genera el codigo con el que se identifica un lote dentro del inventario.
     *
     * <p>El codigo tiene el formato {@code CATEGORIA-NUMERO}. La categoria se limpia
     * de espacios y se pasa a mayusculas para que el mismo lote no quede registrado
     * con codigos distintos (por ejemplo, "lacteos" y " LACTEOS "). Los lotes se
     * numeran a partir de 1, por lo que un numero 0 o negativo no es valido.</p>
     *
     * @param categoria categoria del producto, por ejemplo "lacteos"
     * @param numero    numero consecutivo del lote; debe ser mayor a 0
     * @return el codigo del lote (por ejemplo, {@code "LACTEOS-7"}), o {@code null}
     *         si la categoria es nula o esta vacia
     * @throws IllegalArgumentException si {@code numero} es menor o igual a 0
     */
    public String generarCodigoLote(String categoria, int numero) {
        if (categoria == null || categoria.isBlank()) {
            return null;
        }
        if (numero <= 0) {
            throw new IllegalArgumentException("El numero de lote debe ser mayor a 0");
        }
        return categoria.trim().toUpperCase() + "-" + numero;
    }
}
