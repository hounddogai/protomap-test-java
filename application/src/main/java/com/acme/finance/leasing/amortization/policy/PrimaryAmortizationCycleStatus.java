package com.acme.finance.leasing.amortization.policy;

/** Where a primary amortization cycle is in its life cycle. */
public enum PrimaryAmortizationCycleStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    PrimaryAmortizationCycleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
