package com.acme.finance.cashmgmt.cashposition.target;

/** Where a cash position manifest is in its life cycle. */
public enum CashPositionManifestStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    CashPositionManifestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
