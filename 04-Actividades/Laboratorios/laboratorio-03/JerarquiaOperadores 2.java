public class JerarquiaOperadores {
    public static void main(String[] args) {

        /* Calculo a mano de: 10 + 5 * 2 - 8 / 4
        1) 5 * 2 = 10
        2) 8 / 4 = 2
        3) 10 + 10 - 2 = 18
        Resultado esperado: 18 */

        int resulado = 10 + 5 * 2 - 8 / 4;
        System.out.println("Resultado de 10 + 5 * 2 - 8 / 4 = " + resulado);

        int a = 4, b = 3, c = 2;
        int resultado2 = (a + b) * c - a / b;

        /* Orden en que se resolvio (a + b) * c - a / b
        1) Parentesis: (4 + 3) = 7
        2) Multiplicacion: 7 * 2 = 14 
        3) Division entera: 4 / 3 = 1 (Java trunca el decimal)
        4) Resta: 14 - 1 = 13 */

        System.out.println("Resultado de (a + b) * c - a / b" + resultado2);

        int x = 6, y = 3, z = 2;
        boolean comparacion = (x > y) && (z < y);
        System.out.println("Resultado de (x > y) && (z < y) = " + comparacion);
    }
}