package com.acme.finance.taxops.taxlot.forecast;

/** Where a tax lot baseline is in its life cycle. */
public enum TaxLotBaselineStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    TaxLotBaselineStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
