package com.acme.finance.credit.exposure.allocation;

/** Where a adaptive exposure allocation is in its life cycle. */
public enum AdaptiveExposureAllocationStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    AdaptiveExposureAllocationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
