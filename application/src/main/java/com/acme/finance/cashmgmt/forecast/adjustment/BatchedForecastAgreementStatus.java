package com.acme.finance.cashmgmt.forecast.adjustment;

/** Where a batched forecast agreement is in its life cycle. */
public enum BatchedForecastAgreementStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    BatchedForecastAgreementStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
