package com.acme.finance.leasing.amortization.amortizationrule;

/** Where a amortization rollup is in its life cycle. */
public enum AmortizationRollupStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    AmortizationRollupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
