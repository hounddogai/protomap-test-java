package com.acme.finance.closeops.reconciliation.group;

/** Where a reconciliation claim is in its life cycle. */
public enum ReconciliationClaimStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    ReconciliationClaimStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
