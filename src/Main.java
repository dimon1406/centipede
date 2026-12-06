import java.util.Scanner;

class Main{
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("How many legs do centipedes have");
        int quantity = scan.nextInt();

        Centipede cen = new Centipede(quantity);

        try{
            for(int i=1; i<quantity+1;i++){
                new Thread(new LogicForCentipede(cen,i), "thread "+ i+" ").start();
            }

            Thread.sleep(5000);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}