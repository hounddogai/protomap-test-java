package com.acme.finance.cashmgmt.sweep.segment;

/** Where a sweep summary is in its life cycle. */
public enum SweepSummaryStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    SweepSummaryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
