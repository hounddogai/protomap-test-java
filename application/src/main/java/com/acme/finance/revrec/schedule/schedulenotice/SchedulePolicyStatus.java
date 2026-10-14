package com.acme.finance.revrec.schedule.schedulenotice;

/** Where a schedule policy is in its life cycle. */
public enum SchedulePolicyStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    SchedulePolicyStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
