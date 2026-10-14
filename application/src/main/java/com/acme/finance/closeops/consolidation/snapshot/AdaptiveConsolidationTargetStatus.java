package com.acme.finance.closeops.consolidation.snapshot;

/** Where a adaptive consolidation target is in its life cycle. */
public enum AdaptiveConsolidationTargetStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    AdaptiveConsolidationTargetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
