package com.acme.finance.taxops.taxreturn.audit;

/** Where a default tax return baseline is in its life cycle. */
public enum DefaultTaxReturnBaselineStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    DefaultTaxReturnBaselineStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
