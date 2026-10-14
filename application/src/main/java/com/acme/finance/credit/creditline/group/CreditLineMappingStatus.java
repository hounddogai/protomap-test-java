package com.acme.finance.credit.creditline.group;

/** Where a credit line mapping is in its life cycle. */
public enum CreditLineMappingStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    CreditLineMappingStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
