package com.acme.finance.credit.rating.threshold;

/** Where a rating proposal is in its life cycle. */
public enum RatingProposalStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    RatingProposalStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
