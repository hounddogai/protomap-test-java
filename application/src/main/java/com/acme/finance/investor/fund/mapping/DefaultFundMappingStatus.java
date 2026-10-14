package com.acme.finance.investor.fund.mapping;

/** Where a default fund mapping is in its life cycle. */
public enum DefaultFundMappingStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    DefaultFundMappingStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
