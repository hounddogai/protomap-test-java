package com.acme.finance.closeops.accrual.slot;

/** Where a pending accrual manifest is in its life cycle. */
public enum PendingAccrualManifestStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    PendingAccrualManifestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
