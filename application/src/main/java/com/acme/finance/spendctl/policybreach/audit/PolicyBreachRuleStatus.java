package com.acme.finance.spendctl.policybreach.audit;

/** Where a policy breach rule is in its life cycle. */
public enum PolicyBreachRuleStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    PolicyBreachRuleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
