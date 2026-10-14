package com.acme.finance.regreport.filing.checkpoint;

public final class FilingSnapshots {
    private FilingSnapshots() {}

    /** Starts a filing snapshot in status requested. */
    public static FilingSnapshot newFilingSnapshot(String code, String label) {
        return new FilingSnapshot(code, label, 0.0, 0, "", 0, 0.0, FilingSnapshotStatus.REQUESTED);
    }
}
