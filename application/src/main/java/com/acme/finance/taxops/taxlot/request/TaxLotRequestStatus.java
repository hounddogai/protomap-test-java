package com.acme.finance.taxops.taxlot.request;

/** Where a tax lot request is in its life cycle. */
public enum TaxLotRequestStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    TaxLotRequestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
