package com.acme.finance.revrec.schedule.schedulenotice;

/** Where a strict schedule notice is in its life cycle. */
public enum StrictScheduleNoticeStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    StrictScheduleNoticeStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
