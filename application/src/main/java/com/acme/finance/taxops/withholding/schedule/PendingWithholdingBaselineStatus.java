package com.acme.finance.taxops.withholding.schedule;

/** Where a pending withholding baseline is in its life cycle. */
public enum PendingWithholdingBaselineStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    PendingWithholdingBaselineStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
