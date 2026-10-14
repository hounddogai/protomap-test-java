package com.acme.finance.leasing.rightofuse.exception;

/** Where a right of use exception is in its life cycle. */
public enum RightOfUseExceptionStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    RightOfUseExceptionStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
