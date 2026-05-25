import java.util.ArrayList;
public class Pedido {
    private String nombreCliente;
    private ArrayList<Pizza> listapizzas;

    public Pedido(String nombreCliente) {
        this.nombreCliente = nombreCliente;
        this.listapizzas = new ArrayList<>();

    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public void agregarPizza(Pizza pizza) {
        listapizzas.add(pizza);
    }

    public void mostrarPedido() {
        System.out.println("Nombre Cliente:" + nombreCliente);
        for (int i = 0; i < listapizzas.size(); i++) {
            listapizzas.get(i).mostrarInfo();
        }
    }
}