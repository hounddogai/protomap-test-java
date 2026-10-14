package com.acme.finance.taxops.taxreturn.group;

/** Where a tax return group is in its life cycle. */
public enum TaxReturnGroupStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    TaxReturnGroupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
