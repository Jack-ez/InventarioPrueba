
import java.util.HashMap;

public class InventarioTopDown {
	
	    static HashMap<String, Integer> memo =
	            new HashMap<>();

	    public static int resolver(Producto[] productos,
	                               int n,
	                               int capacidad,
	                               int presupuesto) {

	        if (n == 0 || capacidad == 0 || presupuesto == 0) {
	            return 0;
	        }

	        String clave =
	                n + "-" + capacidad + "-" + presupuesto;

	        if (memo.containsKey(clave)) {
	            return memo.get(clave);
	        }

	        Producto actual = productos[n - 1];

	        int resultado;

	        if (actual.peso > capacidad ||
	                actual.costo > presupuesto) {

	            resultado = resolver(productos,
	                    n - 1,
	                    capacidad,
	                    presupuesto);

	        } else {

	            int incluir = actual.valor +
	                    resolver(productos,
	                            n - 1,
	                            capacidad - actual.peso,
	                            presupuesto - actual.costo);

	            int excluir = resolver(productos,
	                    n - 1,
	                    capacidad,
	                    presupuesto);

	            resultado = Math.max(incluir, excluir);
	        }

	        memo.put(clave, resultado);

	        return resultado;
	    }

	    public static void main(String[] args) {

	        Producto[] productos = {

	                new Producto("Laptop", 500, 3, 400),
	                new Producto("Monitor", 300, 4, 250),
	                new Producto("Teclado", 150, 1, 100),
	                new Producto("Mouse", 100, 1, 50),
	                new Producto("Impresora", 350, 5, 300),
	                new Producto("Tablet", 250, 2, 200)

	        };

	        int capacidad = 7;
	        int presupuesto = 700;

	        long inicio = System.nanoTime();

	        int resultado = resolver(productos,
	                productos.length,
	                capacidad,
	                presupuesto);

	        long fin = System.nanoTime();

	        System.out.println("===== ENFOQUE TOP-DOWN =====");
	        System.out.println("Beneficio máximo: " + resultado);
	        System.out.println("Tiempo de ejecución: "
	                + (fin - inicio) + " ns");
	    }
	}
