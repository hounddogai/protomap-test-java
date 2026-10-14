package com.acme.finance.revrec.standaloneprice.draft;

/** Where a standalone price draft is in its life cycle. */
public enum StandalonePriceDraftStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    StandalonePriceDraftStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
