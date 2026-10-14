package com.acme.finance.revrec.deferral.audit;

/** Where a tiered deferral snapshot is in its life cycle. */
public enum TieredDeferralSnapshotStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    TieredDeferralSnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
