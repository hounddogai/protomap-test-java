package com.acme.finance.credit.creditline.quota;

/** Where a manual credit line group is in its life cycle. */
public enum ManualCreditLineGroupStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    ManualCreditLineGroupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
