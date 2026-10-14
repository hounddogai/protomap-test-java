package com.acme.finance.revrec.schedule.schedulebatch;

/** Where a schedule template is in its life cycle. */
public enum ScheduleTemplateStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    ScheduleTemplateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
