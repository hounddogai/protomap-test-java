package com.acme.finance.revrec.standaloneprice.checkpoint;

/** Where a standalone price claim is in its life cycle. */
public enum StandalonePriceClaimStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    StandalonePriceClaimStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
