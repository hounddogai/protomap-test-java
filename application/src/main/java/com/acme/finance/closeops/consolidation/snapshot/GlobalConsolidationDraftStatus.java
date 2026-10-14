package com.acme.finance.closeops.consolidation.snapshot;

/** Where a global consolidation draft is in its life cycle. */
public enum GlobalConsolidationDraftStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    GlobalConsolidationDraftStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
