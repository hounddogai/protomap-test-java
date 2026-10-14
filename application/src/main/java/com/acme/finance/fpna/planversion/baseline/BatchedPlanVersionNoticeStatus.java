package com.acme.finance.fpna.planversion.baseline;

/** Where a batched plan version notice is in its life cycle. */
public enum BatchedPlanVersionNoticeStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    BatchedPlanVersionNoticeStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
