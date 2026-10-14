package com.acme.finance.spendctl.spendlimit.claim;

/** Where a tiered spend limit rule is in its life cycle. */
public enum TieredSpendLimitRuleStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    TieredSpendLimitRuleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
