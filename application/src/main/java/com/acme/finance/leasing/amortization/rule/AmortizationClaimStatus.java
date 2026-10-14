package com.acme.finance.leasing.amortization.rule;

/** Where a amortization claim is in its life cycle. */
public enum AmortizationClaimStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    AmortizationClaimStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
