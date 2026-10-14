package com.acme.finance.cashmgmt.cashposition.audit;

/** Where a tiered cash position audit is in its life cycle. */
public enum TieredCashPositionAuditStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    TieredCashPositionAuditStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
