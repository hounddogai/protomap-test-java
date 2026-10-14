package com.acme.finance.fpna.driver.tier;

/** Where a weighted driver tier is in its life cycle. */
public enum WeightedDriverTierStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    WeightedDriverTierStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
