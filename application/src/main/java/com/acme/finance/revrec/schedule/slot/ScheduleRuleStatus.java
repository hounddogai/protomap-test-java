package com.acme.finance.revrec.schedule.slot;

/** Where a schedule rule is in its life cycle. */
public enum ScheduleRuleStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    ScheduleRuleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
