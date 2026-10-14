package com.acme.finance.cashmgmt.cashposition.target;

/** Where a manual cash position bundle is in its life cycle. */
public enum ManualCashPositionBundleStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    ManualCashPositionBundleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
