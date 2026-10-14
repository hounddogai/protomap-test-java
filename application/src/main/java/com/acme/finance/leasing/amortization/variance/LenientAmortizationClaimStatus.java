package com.acme.finance.leasing.amortization.variance;

/** Where a lenient amortization claim is in its life cycle. */
public enum LenientAmortizationClaimStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    LenientAmortizationClaimStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
