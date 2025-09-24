public class ElementosInteiros {
    public static void main(String[] args) {
        //ATIVIDADE 02
        int elementos[] = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        
        for(int i = 0; i < elementos.length; i++) {
            if (elementos[i] % 2 == 0) {
                System.out.println("Elemento par: " + elementos[i]);
            }
        }
    }
}
