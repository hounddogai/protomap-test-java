package com.acme.finance.revrec.schedule.rollup;

/** Where a legacy schedule threshold is in its life cycle. */
public enum LegacyScheduleThresholdStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    LegacyScheduleThresholdStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
