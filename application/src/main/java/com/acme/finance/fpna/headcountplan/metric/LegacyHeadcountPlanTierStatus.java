package com.acme.finance.fpna.headcountplan.metric;

/** Where a legacy headcount plan tier is in its life cycle. */
public enum LegacyHeadcountPlanTierStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    LegacyHeadcountPlanTierStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
