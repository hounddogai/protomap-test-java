package com.acme.finance.fpna.planversion.profile;

/** Where a capped plan version profile is in its life cycle. */
public enum CappedPlanVersionProfileStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    CappedPlanVersionProfileStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
