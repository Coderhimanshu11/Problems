package com.example.Thread;

public class DaemonThread {

    public static void main(String[] args) {

        Thread daemonThread= new Thread(() -> {
            while(true){
                System.out.println("Thread 1 starting");
                try{
                    Thread.sleep(2000);
                }catch (InterruptedException e){
                   e.printStackTrace();
                }
            }
        });
        daemonThread.setDaemon(true);
        daemonThread.start();

    }
}
