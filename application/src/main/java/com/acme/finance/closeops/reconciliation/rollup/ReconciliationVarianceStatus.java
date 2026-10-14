package com.acme.finance.closeops.reconciliation.rollup;

/** Where a reconciliation variance is in its life cycle. */
public enum ReconciliationVarianceStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    ReconciliationVarianceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
