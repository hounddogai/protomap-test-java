package com.acme.finance.revrec.deferral.slot;

public final class DeferralSnapshots {
    private DeferralSnapshots() {}

    /** Starts a deferral snapshot in status proposed. */
    public static DeferralSnapshot newDeferralSnapshot(String code, String title) {
        return new DeferralSnapshot(code, title, 0.0, 0.0, 0.0, "", 0.0, "", false, DeferralSnapshotStatus.PROPOSED);
    }
}
