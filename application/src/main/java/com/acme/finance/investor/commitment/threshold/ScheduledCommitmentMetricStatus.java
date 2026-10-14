package com.acme.finance.investor.commitment.threshold;

/** Where a scheduled commitment metric is in its life cycle. */
public enum ScheduledCommitmentMetricStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    ScheduledCommitmentMetricStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
