package com.acme.finance.spendctl.receipt.plan;

/** Where a seasonal receipt plan is in its life cycle. */
public enum SeasonalReceiptPlanStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    SeasonalReceiptPlanStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
