package com.acme.finance.revrec.schedule.group;

/** Where a schedule checkpoint is in its life cycle. */
public enum ScheduleCheckpointStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    ScheduleCheckpointStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
