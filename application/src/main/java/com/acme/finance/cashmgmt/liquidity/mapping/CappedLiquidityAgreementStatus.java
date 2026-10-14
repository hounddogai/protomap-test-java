package com.acme.finance.cashmgmt.liquidity.mapping;

/** Where a capped liquidity agreement is in its life cycle. */
public enum CappedLiquidityAgreementStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    CappedLiquidityAgreementStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
