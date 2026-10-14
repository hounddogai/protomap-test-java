package com.acme.finance.leasing.amortization.amortizationcycle;

/** Where a amortization segment is in its life cycle. */
public enum AmortizationSegmentStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    AmortizationSegmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
