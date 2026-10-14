package com.acme.finance.fpna.headcountplan.defaultplanledger;

/** Where a fallback headcount plan adjustment is in its life cycle. */
public enum FallbackHeadcountPlanAdjustmentStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    FallbackHeadcountPlanAdjustmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
