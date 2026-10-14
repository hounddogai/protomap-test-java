package com.acme.finance.closeops.periodclose.rule;

/** Where a period close rule is in its life cycle. */
public enum PeriodCloseRuleStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    PeriodCloseRuleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
