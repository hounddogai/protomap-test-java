package com.acme.finance.leasing.amortization.template;

/** Where a global amortization override is in its life cycle. */
public enum GlobalAmortizationOverrideStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    GlobalAmortizationOverrideStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
