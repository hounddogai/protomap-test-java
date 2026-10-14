package com.acme.finance.leasing.lease.checkpoint;

/** Where a regional lease score is in its life cycle. */
public enum RegionalLeaseScoreStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    RegionalLeaseScoreStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
