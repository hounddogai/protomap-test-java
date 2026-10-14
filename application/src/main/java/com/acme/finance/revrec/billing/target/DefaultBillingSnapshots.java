package com.acme.finance.revrec.billing.target;

public final class DefaultBillingSnapshots {
    private DefaultBillingSnapshots() {}

    /** Starts a default billing snapshot in status created. */
    public static DefaultBillingSnapshot newDefaultBillingSnapshot(String code, String name) {
        return new DefaultBillingSnapshot(code, name, 0, 0.0, "", "", DefaultBillingSnapshotStatus.CREATED);
    }
}
