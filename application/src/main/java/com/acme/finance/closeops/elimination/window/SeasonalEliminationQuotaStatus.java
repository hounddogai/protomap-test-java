package com.acme.finance.closeops.elimination.window;

/** Where a seasonal elimination quota is in its life cycle. */
public enum SeasonalEliminationQuotaStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    SeasonalEliminationQuotaStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
