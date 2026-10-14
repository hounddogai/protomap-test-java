package com.acme.finance.cashmgmt.cashposition.positiondraft;

/** Where a regional cash position bundle is in its life cycle. */
public enum RegionalCashPositionBundleStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    RegionalCashPositionBundleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
