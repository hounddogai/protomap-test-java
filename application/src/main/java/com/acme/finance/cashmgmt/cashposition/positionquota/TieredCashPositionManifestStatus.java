package com.acme.finance.cashmgmt.cashposition.positionquota;

/** Where a tiered cash position manifest is in its life cycle. */
public enum TieredCashPositionManifestStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    TieredCashPositionManifestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
