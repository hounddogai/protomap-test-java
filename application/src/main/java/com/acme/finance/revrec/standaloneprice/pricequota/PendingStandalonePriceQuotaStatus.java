package com.acme.finance.revrec.standaloneprice.pricequota;

/** Where a pending standalone price quota is in its life cycle. */
public enum PendingStandalonePriceQuotaStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    PendingStandalonePriceQuotaStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
