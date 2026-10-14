package com.acme.finance.cashmgmt.pool.threshold;

/** Where a tiered pool budget is in its life cycle. */
public enum TieredPoolBudgetStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    TieredPoolBudgetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
