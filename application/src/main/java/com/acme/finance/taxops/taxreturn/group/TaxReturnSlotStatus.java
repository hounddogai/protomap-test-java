package com.acme.finance.taxops.taxreturn.group;

/** Where a tax return slot is in its life cycle. */
public enum TaxReturnSlotStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    TaxReturnSlotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
