package com.acme.finance.fpna.planversion.allocation;

/** Where a manual plan version budget is in its life cycle. */
public enum ManualPlanVersionBudgetStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    ManualPlanVersionBudgetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
