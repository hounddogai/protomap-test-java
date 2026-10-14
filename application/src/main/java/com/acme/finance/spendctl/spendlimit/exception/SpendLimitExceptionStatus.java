package com.acme.finance.spendctl.spendlimit.exception;

/** Where a spend limit exception is in its life cycle. */
public enum SpendLimitExceptionStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    SpendLimitExceptionStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
