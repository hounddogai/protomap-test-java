package com.acme.finance.revrec.standaloneprice.pricemanifest;

/** Where a adaptive standalone price quota is in its life cycle. */
public enum AdaptiveStandalonePriceQuotaStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    AdaptiveStandalonePriceQuotaStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
