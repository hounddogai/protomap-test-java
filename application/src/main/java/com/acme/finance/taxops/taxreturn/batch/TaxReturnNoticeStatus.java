package com.acme.finance.taxops.taxreturn.batch;

/** Where a tax return notice is in its life cycle. */
public enum TaxReturnNoticeStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    TaxReturnNoticeStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
