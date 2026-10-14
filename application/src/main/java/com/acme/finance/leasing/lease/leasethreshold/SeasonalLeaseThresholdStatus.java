package com.acme.finance.leasing.lease.leasethreshold;

/** Where a seasonal lease threshold is in its life cycle. */
public enum SeasonalLeaseThresholdStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    SeasonalLeaseThresholdStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
