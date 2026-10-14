package com.acme.finance.regreport.filing.window;

public final class GlobalFilingSnapshots {
    private GlobalFilingSnapshots() {}

    /** Starts a global filing snapshot in status proposed. */
    public static GlobalFilingSnapshot newGlobalFilingSnapshot(String code, String title) {
        return new GlobalFilingSnapshot(code, title, "", 0, "", 0, "", 0.0, 0, GlobalFilingSnapshotStatus.PROPOSED);
    }
}
