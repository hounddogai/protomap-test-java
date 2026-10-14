package com.acme.finance.revrec.deferral.audit;

public final class TieredDeferralSnapshots {
    private TieredDeferralSnapshots() {}

    /** Starts a tiered deferral snapshot in status requested. */
    public static TieredDeferralSnapshot newTieredDeferralSnapshot(String code, String name) {
        return new TieredDeferralSnapshot(code, name, "", 0.0, false, 0, 0.0, TieredDeferralSnapshotStatus.REQUESTED);
    }
}
