package com.acme.finance.closeops.reconciliation.metric;

/** Where a reconciliation metric is in its life cycle. */
public enum ReconciliationMetricStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    ReconciliationMetricStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
