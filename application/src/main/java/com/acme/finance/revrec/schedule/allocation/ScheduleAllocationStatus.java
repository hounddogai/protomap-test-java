package com.acme.finance.revrec.schedule.allocation;

/** Where a schedule allocation is in its life cycle. */
public enum ScheduleAllocationStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    ScheduleAllocationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
