package com.acme.finance.leasing.rightofuse.usetier;

/** Where a right of use budget is in its life cycle. */
public enum RightOfUseBudgetStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    RightOfUseBudgetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
