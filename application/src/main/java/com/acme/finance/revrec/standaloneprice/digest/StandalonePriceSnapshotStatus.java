package com.acme.finance.revrec.standaloneprice.digest;

/** Where a standalone price snapshot is in its life cycle. */
public enum StandalonePriceSnapshotStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    StandalonePriceSnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
