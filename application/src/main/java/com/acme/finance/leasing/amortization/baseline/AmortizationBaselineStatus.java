package com.acme.finance.leasing.amortization.baseline;

/** Where a amortization baseline is in its life cycle. */
public enum AmortizationBaselineStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    AmortizationBaselineStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
