package com.acme.finance.investor.fund.preference;

/** Where a manual fund mapping is in its life cycle. */
public enum ManualFundMappingStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    ManualFundMappingStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
