package com.acme.finance.investor.fund.tier;

/** Where a seasonal fund record is in its life cycle. */
public enum SeasonalFundRecordStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    SeasonalFundRecordStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
