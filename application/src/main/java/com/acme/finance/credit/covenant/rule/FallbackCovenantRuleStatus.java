package com.acme.finance.credit.covenant.rule;

/** Where a fallback covenant rule is in its life cycle. */
public enum FallbackCovenantRuleStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    FallbackCovenantRuleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
