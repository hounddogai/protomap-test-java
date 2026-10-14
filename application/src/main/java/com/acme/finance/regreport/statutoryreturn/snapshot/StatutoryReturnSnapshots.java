package com.acme.finance.regreport.statutoryreturn.snapshot;

public final class StatutoryReturnSnapshots {
    private StatutoryReturnSnapshots() {}

    /** Starts a statutory return snapshot in status proposed. */
    public static StatutoryReturnSnapshot newStatutoryReturnSnapshot(String code, String label) {
        return new StatutoryReturnSnapshot(code, label, 0, "", 0.0, StatutoryReturnSnapshotStatus.PROPOSED);
    }
}
