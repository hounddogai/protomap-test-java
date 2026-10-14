package com.acme.finance.fpna.variance.baseline;

/** Where a batched variance profile is in its life cycle. */
public enum BatchedVarianceProfileStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    BatchedVarianceProfileStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
