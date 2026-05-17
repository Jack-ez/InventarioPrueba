
public class InventarioBottomUp {

	    public static int resolver(Producto[] productos,
	                               int capacidad,
	                               int presupuesto) {

	        int n = productos.length;

	        int[][][] dp =
	                new int[n + 1][capacidad + 1][presupuesto + 1];

	        for (int i = 1; i <= n; i++) {

	            Producto p = productos[i - 1];

	            for (int w = 0; w <= capacidad; w++) {

	                for (int b = 0; b <= presupuesto; b++) {

	                    if (p.peso <= w && p.costo <= b) {

	                        dp[i][w][b] = Math.max(
	                                p.valor +
	                                dp[i - 1][w - p.peso][b - p.costo],

	                                dp[i - 1][w][b]
	                        );

	                    } else {

	                        dp[i][w][b] = dp[i - 1][w][b];
	                    }
	                }
	            }
	        }

	        return dp[n][capacidad][presupuesto];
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
	                capacidad,
	                presupuesto);

	        long fin = System.nanoTime();

	        System.out.println("===== ENFOQUE BOTTOM-UP =====");
	        System.out.println("Beneficio máximo: " + resultado);
	        System.out.println("Tiempo de ejecución: "
	                + (fin - inicio) + " ns");
	    }
	}
