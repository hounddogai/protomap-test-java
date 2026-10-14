package com.acme.finance.taxops.taxlot.bundle;

/** Where a adaptive tax lot draft is in its life cycle. */
public enum AdaptiveTaxLotDraftStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    AdaptiveTaxLotDraftStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
