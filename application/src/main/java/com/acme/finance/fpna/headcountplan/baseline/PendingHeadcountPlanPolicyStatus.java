package com.acme.finance.fpna.headcountplan.baseline;

/** Where a pending headcount plan policy is in its life cycle. */
public enum PendingHeadcountPlanPolicyStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    PendingHeadcountPlanPolicyStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
