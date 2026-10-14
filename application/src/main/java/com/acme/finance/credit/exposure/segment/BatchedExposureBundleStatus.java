package com.acme.finance.credit.exposure.segment;

/** Where a batched exposure bundle is in its life cycle. */
public enum BatchedExposureBundleStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    BatchedExposureBundleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
