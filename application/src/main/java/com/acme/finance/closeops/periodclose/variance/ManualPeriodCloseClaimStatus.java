package com.acme.finance.closeops.periodclose.variance;

/** Where a manual period close claim is in its life cycle. */
public enum ManualPeriodCloseClaimStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    ManualPeriodCloseClaimStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
