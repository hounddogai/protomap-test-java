package com.acme.finance.credit.limitbreach.group;

/** Where a limit breach group is in its life cycle. */
public enum LimitBreachGroupStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    LimitBreachGroupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
