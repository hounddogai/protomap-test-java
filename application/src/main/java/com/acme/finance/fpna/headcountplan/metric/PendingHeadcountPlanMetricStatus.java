package com.acme.finance.fpna.headcountplan.metric;

/** Where a pending headcount plan metric is in its life cycle. */
public enum PendingHeadcountPlanMetricStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    PendingHeadcountPlanMetricStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
