package com.acme.finance.fpna.driver.snapshot;

public final class AdaptiveDriverSnapshots {
    private AdaptiveDriverSnapshots() {}

    /** Starts a adaptive driver snapshot in status draft. */
    public static AdaptiveDriverSnapshot newAdaptiveDriverSnapshot(String code, String title) {
        return new AdaptiveDriverSnapshot(code, title, 0, "", 0, 0, 0.0, AdaptiveDriverSnapshotStatus.DRAFT);
    }
}
