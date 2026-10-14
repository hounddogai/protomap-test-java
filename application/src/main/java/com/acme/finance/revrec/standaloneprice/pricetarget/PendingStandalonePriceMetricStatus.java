package com.acme.finance.revrec.standaloneprice.pricetarget;

/** Where a pending standalone price metric is in its life cycle. */
public enum PendingStandalonePriceMetricStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    PendingStandalonePriceMetricStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
