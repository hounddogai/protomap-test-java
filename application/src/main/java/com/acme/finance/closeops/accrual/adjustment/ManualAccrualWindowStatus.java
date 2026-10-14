package com.acme.finance.closeops.accrual.adjustment;

/** Where a manual accrual window is in its life cycle. */
public enum ManualAccrualWindowStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    ManualAccrualWindowStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
