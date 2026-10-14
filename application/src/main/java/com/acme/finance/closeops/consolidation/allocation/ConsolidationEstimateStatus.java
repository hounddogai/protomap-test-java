package com.acme.finance.closeops.consolidation.allocation;

/** Where a consolidation estimate is in its life cycle. */
public enum ConsolidationEstimateStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    ConsolidationEstimateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
