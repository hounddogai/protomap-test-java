package com.acme.finance.kit.clock;

public final class Clocks {
    private Clocks() {}

    public static Clock system() {
        return new SystemClock();
    }
}
