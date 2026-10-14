package com.acme.finance.kit.clock;

/** StepClock advances by step seconds every time it is read. */
public final class StepClock implements Clock {
    private int current;
    private final int step;

    public StepClock(int current, int step) {
        this.current = current;
        this.step = step;
    }

    public int getCurrent() {
        return current;
    }

    public void setCurrent(int current) {
        this.current = current;
    }

    public int getStep() {
        return step;
    }

    @Override
    public int now() {
        int at = current;
        this.current = current + step;
        return at;
    }
}
