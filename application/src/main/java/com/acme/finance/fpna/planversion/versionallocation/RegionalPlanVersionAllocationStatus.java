package com.acme.finance.fpna.planversion.versionallocation;

/** Where a regional plan version allocation is in its life cycle. */
public enum RegionalPlanVersionAllocationStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    RegionalPlanVersionAllocationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
