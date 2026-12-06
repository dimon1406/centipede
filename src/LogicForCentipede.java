public class LogicForCentipede implements Runnable {
    private Centipede cen;
    private int numberLeg;

    LogicForCentipede(Centipede cen, int numberLeg){
        this.cen= cen;
        this.numberLeg = numberLeg;
    }

    @Override
    public void run(){
        try {
            synchronized (cen){
                while(cen.isLegs(numberLeg) && cen.getCurrentlyLeg() != numberLeg){
                        wait();
                    }

                Thread.sleep(1000);
                System.out.println(Thread.currentThread().getName() +
                        "Centipede turn " + numberLeg + " turn");
                cen.turnLeg();
                cen.notifyAll();
            }
        } catch (InterruptedException e){
            System.out.println(e.getMessage());
        }
    }

}
