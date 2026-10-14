package com.acme.finance.credit.exposure.overrideitem;

/** Where a pending exposure rollup is in its life cycle. */
public enum PendingExposureRollupStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    PendingExposureRollupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
