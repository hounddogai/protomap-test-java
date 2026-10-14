package com.acme.finance.closeops.reconciliation.budget;

/** Where a reconciliation notice is in its life cycle. */
public enum ReconciliationNoticeStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    ReconciliationNoticeStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
