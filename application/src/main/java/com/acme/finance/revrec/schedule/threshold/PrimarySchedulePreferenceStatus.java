package com.acme.finance.revrec.schedule.threshold;

/** Where a primary schedule preference is in its life cycle. */
public enum PrimarySchedulePreferenceStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    PrimarySchedulePreferenceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
