class Semaphore {

    private final int max;   // maximális hely
    private int free;        // még szabad helyek száma

    public Semaphore(int n) {
        max = n;
        free = n;
    }

    // p() – foglalás
    // Ha nincs szabad hely, vár, amíg lesz.
    // Nem kapjuk el az InterruptedException-t, ezért throws.
    public synchronized void p() throws InterruptedException {
        while (free == 0) {
            wait();
        }
        free--;            // sosem megy 0 alá, mert free==0-nál várunk
    }

    // v() – felszabadítás
    // Csak akkor növel, ha még nem értük el a max-ot.
    public synchronized void v() {
        if (free < max) {
            free++;
            notifyAll();   // lehet, hogy valaki p()-ben vár
        }
    }

    // még szabad helyek száma
    public synchronized int getFree() {
        return free;
    }
}
