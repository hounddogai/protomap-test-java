package com.acme.finance.taxops.filing.filingentry;

public final class FilingSnapshots {
    private FilingSnapshots() {}

    /** Starts a filing snapshot in status created. */
    public static FilingSnapshot newFilingSnapshot(String code, String label) {
        return new FilingSnapshot(code, label, 0.0, 0, 0.0, 0, 0, "", FilingSnapshotStatus.CREATED);
    }
}
