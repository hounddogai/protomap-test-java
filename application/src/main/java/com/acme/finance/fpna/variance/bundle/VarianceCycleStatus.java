package com.acme.finance.fpna.variance.bundle;

/** Where a variance cycle is in its life cycle. */
public enum VarianceCycleStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    VarianceCycleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
