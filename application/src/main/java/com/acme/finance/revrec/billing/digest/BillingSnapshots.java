package com.acme.finance.revrec.billing.digest;

public final class BillingSnapshots {
    private BillingSnapshots() {}

    /** Starts a billing snapshot in status new. */
    public static BillingSnapshot newBillingSnapshot(String code, String label) {
        return new BillingSnapshot(code, label, 0, "", "", "", "", 0.0, 0.0, "", "", BillingSnapshotStatus.NEW);
    }
}
