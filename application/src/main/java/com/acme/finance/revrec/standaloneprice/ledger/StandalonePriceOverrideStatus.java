package com.acme.finance.revrec.standaloneprice.ledger;

/** Where a standalone price override is in its life cycle. */
public enum StandalonePriceOverrideStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    StandalonePriceOverrideStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
