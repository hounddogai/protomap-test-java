package com.acme.finance.revrec.schedule.variance;

/** Where a schedule variance is in its life cycle. */
public enum ScheduleVarianceStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    ScheduleVarianceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
