package com.acme.finance.fpna.driver.summary;

/** Where a primary driver schedule is in its life cycle. */
public enum PrimaryDriverScheduleStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    PrimaryDriverScheduleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
