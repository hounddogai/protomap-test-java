package com.acme.finance.cashmgmt.liquidity.draft;

/** Where a liquidity audit is in its life cycle. */
public enum LiquidityAuditStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    LiquidityAuditStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
