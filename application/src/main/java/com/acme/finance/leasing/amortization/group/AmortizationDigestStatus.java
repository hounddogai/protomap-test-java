package com.acme.finance.leasing.amortization.group;

/** Where a amortization digest is in its life cycle. */
public enum AmortizationDigestStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    AmortizationDigestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
