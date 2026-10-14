package com.acme.finance.taxops.withholding.schedule;

/** Where a rolling withholding schedule is in its life cycle. */
public enum RollingWithholdingScheduleStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    RollingWithholdingScheduleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
