package com.acme.finance.revrec.schedule.metric;

/** Where a scheduled schedule rule is in its life cycle. */
public enum ScheduledScheduleRuleStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    ScheduledScheduleRuleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
