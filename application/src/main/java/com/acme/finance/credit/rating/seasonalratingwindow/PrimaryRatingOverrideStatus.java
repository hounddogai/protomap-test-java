package com.acme.finance.credit.rating.seasonalratingwindow;

/** Where a primary rating override is in its life cycle. */
public enum PrimaryRatingOverrideStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    PrimaryRatingOverrideStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
