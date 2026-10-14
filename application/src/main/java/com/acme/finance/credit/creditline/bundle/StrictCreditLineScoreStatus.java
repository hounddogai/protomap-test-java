package com.acme.finance.credit.creditline.bundle;

/** Where a strict credit line score is in its life cycle. */
public enum StrictCreditLineScoreStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    StrictCreditLineScoreStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
