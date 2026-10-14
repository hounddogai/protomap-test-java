package com.acme.finance.taxops.taxlot.audit;

/** Where a batched tax lot metric is in its life cycle. */
public enum BatchedTaxLotMetricStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    BatchedTaxLotMetricStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
