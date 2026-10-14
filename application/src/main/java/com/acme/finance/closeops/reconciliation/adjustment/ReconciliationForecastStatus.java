package com.acme.finance.closeops.reconciliation.adjustment;

/** Where a reconciliation forecast is in its life cycle. */
public enum ReconciliationForecastStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    ReconciliationForecastStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
