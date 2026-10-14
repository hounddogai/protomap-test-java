package com.acme.finance.regreport.filing.metric;

/** Where a adaptive filing schedule is in its life cycle. */
public enum AdaptiveFilingScheduleStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    AdaptiveFilingScheduleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
