package com.acme.finance.spendctl.policybreach.overrideitem;

/** Where a policy breach cycle is in its life cycle. */
public enum PolicyBreachCycleStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    PolicyBreachCycleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
