package com.acme.finance.revrec.billing.snapshot;

public final class CappedBillingSnapshots {
    private CappedBillingSnapshots() {}

    /** Starts a capped billing snapshot in status idle. */
    public static CappedBillingSnapshot newCappedBillingSnapshot(String code, String title) {
        return new CappedBillingSnapshot(code, title, 0, 0.0, 0.0, CappedBillingSnapshotStatus.IDLE);
    }
}
