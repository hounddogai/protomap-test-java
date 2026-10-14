package com.acme.finance.cashmgmt.cashposition.rule;

/** Where a cash position bundle is in its life cycle. */
public enum CashPositionBundleStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    CashPositionBundleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
