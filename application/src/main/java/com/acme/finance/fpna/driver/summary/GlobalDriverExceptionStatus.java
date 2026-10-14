package com.acme.finance.fpna.driver.summary;

/** Where a global driver exception is in its life cycle. */
public enum GlobalDriverExceptionStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    GlobalDriverExceptionStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
