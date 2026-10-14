package com.acme.finance.fpna.driver.milestone;

/** Where a global driver record is in its life cycle. */
public enum GlobalDriverRecordStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    GlobalDriverRecordStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
