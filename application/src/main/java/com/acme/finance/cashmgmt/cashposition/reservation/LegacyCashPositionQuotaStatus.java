package com.acme.finance.cashmgmt.cashposition.reservation;

/** Where a legacy cash position quota is in its life cycle. */
public enum LegacyCashPositionQuotaStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    LegacyCashPositionQuotaStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
