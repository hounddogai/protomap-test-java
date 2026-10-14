package com.acme.finance.revrec.schedule.rollup;

/** Where a adaptive schedule variance is in its life cycle. */
public enum AdaptiveScheduleVarianceStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    AdaptiveScheduleVarianceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
