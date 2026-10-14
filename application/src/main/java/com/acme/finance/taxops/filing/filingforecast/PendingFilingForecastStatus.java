package com.acme.finance.taxops.filing.filingforecast;

/** Where a pending filing forecast is in its life cycle. */
public enum PendingFilingForecastStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    PendingFilingForecastStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
