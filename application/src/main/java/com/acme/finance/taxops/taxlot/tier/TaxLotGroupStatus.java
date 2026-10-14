package com.acme.finance.taxops.taxlot.tier;

/** Where a tax lot group is in its life cycle. */
public enum TaxLotGroupStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    TaxLotGroupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
