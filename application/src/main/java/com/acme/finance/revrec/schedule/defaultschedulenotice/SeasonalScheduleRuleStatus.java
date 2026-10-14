package com.acme.finance.revrec.schedule.defaultschedulenotice;

/** Where a seasonal schedule rule is in its life cycle. */
public enum SeasonalScheduleRuleStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    SeasonalScheduleRuleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
