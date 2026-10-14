package com.acme.finance.fpna.planversion.variance;

/** Where a fallback plan version variance is in its life cycle. */
public enum FallbackPlanVersionVarianceStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    FallbackPlanVersionVarianceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
