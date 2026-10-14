package com.acme.finance.credit.limitbreach.baseline;

/** Where a limit breach baseline is in its life cycle. */
public enum LimitBreachBaselineStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    LimitBreachBaselineStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
