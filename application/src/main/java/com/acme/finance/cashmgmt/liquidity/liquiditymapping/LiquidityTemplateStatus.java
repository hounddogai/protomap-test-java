package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

/** Where a liquidity template is in its life cycle. */
public enum LiquidityTemplateStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    LiquidityTemplateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
