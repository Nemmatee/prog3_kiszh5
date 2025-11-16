class Semaphore {
    private boolean locked;

    public Semaphore() {
        locked = false;
    }

    public synchronized void lock() throws InterruptedException {
        while (locked) {
            wait();
        }
        locked = true;
    }

    public synchronized void unlock() {
        locked = false;
        notifyAll();
    }

    public synchronized boolean isLocked() {
        return locked;
    }
}
