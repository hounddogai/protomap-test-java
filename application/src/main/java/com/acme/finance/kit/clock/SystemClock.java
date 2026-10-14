package com.acme.finance.kit.clock;

/** SystemClock reads the wall clock. */
public record SystemClock() implements Clock {
    @Override
    public int now() {
        return (int) (System.currentTimeMillis() / 1000L);
    }
}
