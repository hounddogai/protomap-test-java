package com.acme.finance.leasing.amortization.amortizationcycle;

/** Where a amortization mapping is in its life cycle. */
public enum AmortizationMappingStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    AmortizationMappingStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
