package com.acme.finance.revrec.standaloneprice.adjustment;

/** Where a standalone price adjustment is in its life cycle. */
public enum StandalonePriceAdjustmentStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    StandalonePriceAdjustmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
