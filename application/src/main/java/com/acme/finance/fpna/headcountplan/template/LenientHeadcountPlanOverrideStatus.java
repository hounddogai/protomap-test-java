package com.acme.finance.fpna.headcountplan.template;

/** Where a lenient headcount plan override is in its life cycle. */
public enum LenientHeadcountPlanOverrideStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    LenientHeadcountPlanOverrideStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
