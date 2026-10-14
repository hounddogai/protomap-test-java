package com.acme.finance.credit.exposure.group;

/** Where a exposure mapping is in its life cycle. */
public enum ExposureMappingStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    ExposureMappingStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
