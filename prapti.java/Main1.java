class Restaurant {
    boolean available = false;

    synchronized void prepareFood() {
        try {
            while (available)
                wait();
            System.out.println("Chef prepared food");
            available = true;
            notify();
        } catch (InterruptedException e) {
            System.out.println("Error");
        }
    }

    synchronized void serveFood() {
        try {
            while (!available)
                wait();
            System.out.println("Waiter served food");
            available = false;
            notify();
        } catch (InterruptedException e) {
            System.out.println("Error");
        }
    }
}

class Chef extends Thread {
    Restaurant r;

    Chef(Restaurant r) {
        this.r = r;
    }

    public void run() {
        r.prepareFood();
    }
}

class Waiter extends Thread {
    Restaurant r;

    Waiter(Restaurant r) {
        this.r = r;
    }

    public void run() {
        r.serveFood();
    }
}

class Main1 {
    public static void main(String[] args) {
        Restaurant r = new Restaurant();

        Chef c = new Chef(r);
        Waiter w = new Waiter(r);

        c.start();
        w.start();
    }
}