package com.acme.finance.leasing.lease.agreement;

/** Where a lease draft is in its life cycle. */
public enum LeaseDraftStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    LeaseDraftStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
