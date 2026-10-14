package com.acme.finance.credit.rating.entry;

/** Where a rating entry is in its life cycle. */
public enum RatingEntryStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    RatingEntryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
