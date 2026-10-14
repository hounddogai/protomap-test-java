package com.acme.finance.closeops.periodclose.window;

/** Where a period close draft is in its life cycle. */
public enum PeriodCloseDraftStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    PeriodCloseDraftStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
