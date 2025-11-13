class Main{
    public static void  main(String[] args){
        Thread t1 = new MyThread();
        Thread t2 = new MyThread();
        t2.setName("Thread2");
        t1.setName("Thread1");
        t2.start();
        t1.start();
        System.out.println(t1.isAlive());
        System.out.println(Thread.activeCount());
        System.out.println(t1.getState());
    }
}

class MyThread extends Thread{
    @Override
    public void run (){
        for(int i = 0; i <= 5; i++){
            System.out.println(Thread.currentThread().getName() + "count-" + i);
            try{
                Thread.sleep(1000);
            }catch (InterruptedException e){
                System.out.println("Thread interrupted");
            }
        }
    }
}