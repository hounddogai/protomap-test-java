package com.acme.finance.revrec.billing.billingsnapshot;

public final class LegacyBillingSnapshots {
    private LegacyBillingSnapshots() {}

    /** Starts a legacy billing snapshot in status created. */
    public static LegacyBillingSnapshot newLegacyBillingSnapshot(String code, String title) {
        return new LegacyBillingSnapshot(code, title, false, "", 0, 0.0, 0, "", LegacyBillingSnapshotStatus.CREATED);
    }
}
