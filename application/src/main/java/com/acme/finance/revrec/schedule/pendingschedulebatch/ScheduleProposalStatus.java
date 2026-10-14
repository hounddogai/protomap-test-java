package com.acme.finance.revrec.schedule.pendingschedulebatch;

/** Where a schedule proposal is in its life cycle. */
public enum ScheduleProposalStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    ScheduleProposalStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
