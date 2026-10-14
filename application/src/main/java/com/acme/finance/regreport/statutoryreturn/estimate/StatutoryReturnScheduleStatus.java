package com.acme.finance.regreport.statutoryreturn.estimate;

/** Where a statutory return schedule is in its life cycle. */
public enum StatutoryReturnScheduleStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    StatutoryReturnScheduleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
