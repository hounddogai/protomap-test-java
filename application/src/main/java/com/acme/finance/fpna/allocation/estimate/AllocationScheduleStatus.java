package com.acme.finance.fpna.allocation.estimate;

/** Where a allocation schedule is in its life cycle. */
public enum AllocationScheduleStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    AllocationScheduleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
