package com.acme.finance.taxops.taxlot.rollup;

/** Where a tax lot rollup is in its life cycle. */
public enum TaxLotRollupStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    TaxLotRollupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
