package com.acme.finance.revrec.schedule.rule;

/** Where a manual schedule rule is in its life cycle. */
public enum ManualScheduleRuleStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    ManualScheduleRuleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
