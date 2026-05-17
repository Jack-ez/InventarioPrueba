
public class InventarioRecursiva {

	    public static int resolver(Producto[] productos,
	                               int n,
	                               int capacidad,
	                               int presupuesto) {

	        if (n == 0 || capacidad == 0 || presupuesto == 0) {
	            return 0;
	        }

	        Producto actual = productos[n - 1];

	        if (actual.peso > capacidad || actual.costo > presupuesto) {

	            return resolver(productos,
	                    n - 1,
	                    capacidad,
	                    presupuesto);
	        }

	        int incluir = actual.valor +
	                resolver(productos,
	                        n - 1,
	                        capacidad - actual.peso,
	                        presupuesto - actual.costo);

	        int excluir = resolver(productos,
	                n - 1,
	                capacidad,
	                presupuesto);

	        return Math.max(incluir, excluir);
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

	        System.out.println("===== ENFOQUE RECURSIVO =====");
	        System.out.println("Beneficio máximo: " + resultado);
	        System.out.println("Tiempo de ejecución: "
	                + (fin - inicio) + " ns");
	    }
	}
