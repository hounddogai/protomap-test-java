package com.acme.finance.fpna.planversion.versionthreshold;

/** Where a tiered plan version threshold is in its life cycle. */
public enum TieredPlanVersionThresholdStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    TieredPlanVersionThresholdStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
