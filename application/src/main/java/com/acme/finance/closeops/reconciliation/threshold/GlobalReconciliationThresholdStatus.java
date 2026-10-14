package com.acme.finance.closeops.reconciliation.threshold;

/** Where a global reconciliation threshold is in its life cycle. */
public enum GlobalReconciliationThresholdStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    GlobalReconciliationThresholdStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
