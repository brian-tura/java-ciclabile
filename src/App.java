public class App {
    public static void main(String[] args) throws Exception {
        Ciclabile ciclabile = new Ciclabile(new int[] {1, 2, 5, 6,8, 8});

        while (ciclabile.hasAncoraElementi()) {
            System.out.println(ciclabile.getElementoSuccessivo());
        }

        ciclabile.addElemento(10);

        while (ciclabile.hasAncoraElementi()) {
            System.out.println(ciclabile.getElementoSuccessivo());
        }
    }
}
