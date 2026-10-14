package com.acme.finance.credit.rating.exception;

/** Where a strict rating manifest is in its life cycle. */
public enum StrictRatingManifestStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    StrictRatingManifestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
