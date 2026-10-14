package com.acme.finance.regreport.statutoryreturn.snapshot;

/** Where a statutory return snapshot is in its life cycle. */
public enum StatutoryReturnSnapshotStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    StatutoryReturnSnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
