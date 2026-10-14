package com.acme.finance.revrec.standaloneprice.pricetarget;

/** Where a standalone price window is in its life cycle. */
public enum StandalonePriceWindowStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    StandalonePriceWindowStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
