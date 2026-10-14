package com.acme.finance.taxops.withholding.withholdingreview;

/** Where a tiered withholding review is in its life cycle. */
public enum TieredWithholdingReviewStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    TieredWithholdingReviewStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
