package com.acme.finance.fpna.planversion.versionallocation;

/** Where a fallback plan version allocation is in its life cycle. */
public enum FallbackPlanVersionAllocationStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    FallbackPlanVersionAllocationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
