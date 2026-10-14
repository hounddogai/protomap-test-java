package com.acme.finance.fpna.allocation.summary;

/** Where a rolling allocation summary is in its life cycle. */
public enum RollingAllocationSummaryStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    RollingAllocationSummaryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
