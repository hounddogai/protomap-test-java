package com.acme.finance.fpna.variance.baseline;

/** Where a manual variance budget is in its life cycle. */
public enum ManualVarianceBudgetStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    ManualVarianceBudgetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
