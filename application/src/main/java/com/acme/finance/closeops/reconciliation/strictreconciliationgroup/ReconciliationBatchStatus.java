package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

/** Where a reconciliation batch is in its life cycle. */
public enum ReconciliationBatchStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    ReconciliationBatchStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
