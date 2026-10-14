package com.acme.finance.spendctl.policybreach.draft;

/** Where a scheduled policy breach rule is in its life cycle. */
public enum ScheduledPolicyBreachRuleStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    ScheduledPolicyBreachRuleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
