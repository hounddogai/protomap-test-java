package com.acme.finance.leasing.remeasurement.adjustment;

/** Where a pending remeasurement proposal is in its life cycle. */
public enum PendingRemeasurementProposalStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    PendingRemeasurementProposalStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
