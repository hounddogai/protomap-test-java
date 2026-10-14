package com.acme.finance.fpna.headcountplan.planledger;

/** Where a headcount plan policy is in its life cycle. */
public enum HeadcountPlanPolicyStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    HeadcountPlanPolicyStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
