package com.acme.finance.revrec.standaloneprice.estimate;

/** Where a standalone price estimate is in its life cycle. */
public enum StandalonePriceEstimateStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    StandalonePriceEstimateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
