package com.acme.finance.revrec.deferral.slot;

/** Where a deferral snapshot is in its life cycle. */
public enum DeferralSnapshotStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    DeferralSnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
