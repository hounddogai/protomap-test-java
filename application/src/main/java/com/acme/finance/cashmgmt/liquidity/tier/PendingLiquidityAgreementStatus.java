package com.acme.finance.cashmgmt.liquidity.tier;

/** Where a pending liquidity agreement is in its life cycle. */
public enum PendingLiquidityAgreementStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    PendingLiquidityAgreementStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
