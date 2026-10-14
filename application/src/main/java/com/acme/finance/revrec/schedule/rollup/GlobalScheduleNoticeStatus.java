package com.acme.finance.revrec.schedule.rollup;

/** Where a global schedule notice is in its life cycle. */
public enum GlobalScheduleNoticeStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    GlobalScheduleNoticeStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
