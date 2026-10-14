package com.acme.finance.credit.rating.draft;

/** Where a strict rating draft is in its life cycle. */
public enum StrictRatingDraftStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    StrictRatingDraftStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
