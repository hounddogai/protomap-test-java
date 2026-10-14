package com.acme.finance.credit.creditline.group;

/** Where a credit line group is in its life cycle. */
public enum CreditLineGroupStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    CreditLineGroupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
