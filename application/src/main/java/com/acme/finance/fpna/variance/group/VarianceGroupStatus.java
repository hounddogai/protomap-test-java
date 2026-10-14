package com.acme.finance.fpna.variance.group;

/** Where a variance group is in its life cycle. */
public enum VarianceGroupStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    VarianceGroupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
