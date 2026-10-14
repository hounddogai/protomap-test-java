package com.acme.finance.revrec.schedule.defaultschedulenotice;

/** Where a capped schedule group is in its life cycle. */
public enum CappedScheduleGroupStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    CappedScheduleGroupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
