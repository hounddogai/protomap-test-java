package com.acme.finance.taxops.taxlot.profile;

/** Where a tax lot profile is in its life cycle. */
public enum TaxLotProfileStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    TaxLotProfileStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
