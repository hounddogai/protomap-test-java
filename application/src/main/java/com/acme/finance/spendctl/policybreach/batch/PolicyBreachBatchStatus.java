package com.acme.finance.spendctl.policybreach.batch;

/** Where a policy breach batch is in its life cycle. */
public enum PolicyBreachBatchStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    PolicyBreachBatchStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
