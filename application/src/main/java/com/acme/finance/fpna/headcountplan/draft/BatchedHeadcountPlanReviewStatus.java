package com.acme.finance.fpna.headcountplan.draft;

/** Where a batched headcount plan review is in its life cycle. */
public enum BatchedHeadcountPlanReviewStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    BatchedHeadcountPlanReviewStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
