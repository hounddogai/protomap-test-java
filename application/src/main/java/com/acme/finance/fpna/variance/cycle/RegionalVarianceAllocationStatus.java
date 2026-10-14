package com.acme.finance.fpna.variance.cycle;

/** Where a regional variance allocation is in its life cycle. */
public enum RegionalVarianceAllocationStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    RegionalVarianceAllocationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
