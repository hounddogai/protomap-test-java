package com.acme.finance.fpna.variance.variancebundle;

/** Where a weighted variance bundle is in its life cycle. */
public enum WeightedVarianceBundleStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    WeightedVarianceBundleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
