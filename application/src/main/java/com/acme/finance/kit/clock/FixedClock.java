package com.acme.finance.kit.clock;

/** FixedClock always tells the same time. */
public record FixedClock(int at) implements Clock {
    @Override
    public int now() {
        return at;
    }
}
