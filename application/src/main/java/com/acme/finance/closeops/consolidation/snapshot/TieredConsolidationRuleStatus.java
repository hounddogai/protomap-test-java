package com.acme.finance.closeops.consolidation.snapshot;

/** Where a tiered consolidation rule is in its life cycle. */
public enum TieredConsolidationRuleStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    TieredConsolidationRuleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
