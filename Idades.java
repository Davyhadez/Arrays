public class Idades {
    //ATIVIDADE 01
    public static void main(String[] args) {
        int idades[] = {10, 12, 15, 18, 20, 22, 25, 30, 35, 40};
        
        for(int i = 0; i < idades.length; i++) {
            if (idades[i] >= 18) {
                System.out.println("Idade maior ou igual a 18: " + idades[i]);
            }
        }
    }


}