package com.acme.finance.kit.clock;

/** OffsetClock runs ahead of (or behind) another clock by a fixed number of seconds. */
public record OffsetClock(Clock base, int offset) implements Clock {
    @Override
    public int now() {
        return base.now() + offset;
    }
}
