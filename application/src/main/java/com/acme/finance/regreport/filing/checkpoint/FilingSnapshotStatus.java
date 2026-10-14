package com.acme.finance.regreport.filing.checkpoint;

/** Where a filing snapshot is in its life cycle. */
public enum FilingSnapshotStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    FilingSnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
