package com.acme.finance.closeops.periodclose.budget;

/** Where a period close schedule is in its life cycle. */
public enum PeriodCloseScheduleStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    PeriodCloseScheduleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
