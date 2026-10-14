package com.acme.finance.taxops.taxlot.tier;

/** Where a tax lot tier is in its life cycle. */
public enum TaxLotTierStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    TaxLotTierStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
