package com.acme.finance.cashmgmt.cashposition.quota;

/** Where a pending cash position bundle is in its life cycle. */
public enum PendingCashPositionBundleStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    PendingCashPositionBundleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
