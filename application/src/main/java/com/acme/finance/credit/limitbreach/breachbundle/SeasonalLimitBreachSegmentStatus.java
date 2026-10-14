package com.acme.finance.credit.limitbreach.breachbundle;

/** Where a seasonal limit breach segment is in its life cycle. */
public enum SeasonalLimitBreachSegmentStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    SeasonalLimitBreachSegmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
