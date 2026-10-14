package com.acme.finance.closeops.accrual.slot;

/** Where a regional accrual plan is in its life cycle. */
public enum RegionalAccrualPlanStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    RegionalAccrualPlanStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
