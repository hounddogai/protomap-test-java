package com.acme.finance.leasing.renewal.schedule;

/** Where a renewal schedule is in its life cycle. */
public enum RenewalScheduleStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    RenewalScheduleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
