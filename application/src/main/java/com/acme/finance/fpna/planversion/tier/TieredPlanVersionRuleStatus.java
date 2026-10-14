package com.acme.finance.fpna.planversion.tier;

/** Where a tiered plan version rule is in its life cycle. */
public enum TieredPlanVersionRuleStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    TieredPlanVersionRuleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
