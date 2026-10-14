package com.acme.finance.credit.rating.audit;

/** Where a rating tier is in its life cycle. */
public enum RatingTierStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    RatingTierStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
