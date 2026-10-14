package com.acme.finance.revrec.standaloneprice.request;

/** Where a global standalone price variance is in its life cycle. */
public enum GlobalStandalonePriceVarianceStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    GlobalStandalonePriceVarianceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
