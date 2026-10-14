package com.acme.finance.credit.creditline.score;

/** Where a credit line manifest is in its life cycle. */
public enum CreditLineManifestStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    CreditLineManifestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
