package com.acme.finance.closeops.elimination.rule;

/** Where a fallback elimination cycle is in its life cycle. */
public enum FallbackEliminationCycleStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    FallbackEliminationCycleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
