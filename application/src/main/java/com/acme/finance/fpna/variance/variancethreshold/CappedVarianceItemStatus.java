package com.acme.finance.fpna.variance.variancethreshold;

/** Where a capped variance item is in its life cycle. */
public enum CappedVarianceItemStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    CappedVarianceItemStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
