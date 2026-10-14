package com.acme.finance.credit.limitbreach.snapshot;

/** Where a limit breach estimate is in its life cycle. */
public enum LimitBreachEstimateStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    LimitBreachEstimateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
