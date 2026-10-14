package com.acme.finance.regreport.statutoryreturn.returngroup;

public final class TieredStatutoryReturnSnapshots {
    private TieredStatutoryReturnSnapshots() {}

    /** Starts a tiered statutory return snapshot in status created. */
    public static TieredStatutoryReturnSnapshot newTieredStatutoryReturnSnapshot(String code, String title) {
        return new TieredStatutoryReturnSnapshot(
                code,
                title,
                0,
                "",
                0.0,
                0,
                0,
                TieredStatutoryReturnSnapshotStatus.CREATED);
    }
}
