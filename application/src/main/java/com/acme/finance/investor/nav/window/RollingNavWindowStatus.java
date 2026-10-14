package com.acme.finance.investor.nav.window;

/** Where a rolling nav window is in its life cycle. */
public enum RollingNavWindowStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    RollingNavWindowStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
