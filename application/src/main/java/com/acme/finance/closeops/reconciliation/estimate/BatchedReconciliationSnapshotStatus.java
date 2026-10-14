package com.acme.finance.closeops.reconciliation.estimate;

/** Where a batched reconciliation snapshot is in its life cycle. */
public enum BatchedReconciliationSnapshotStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    BatchedReconciliationSnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
