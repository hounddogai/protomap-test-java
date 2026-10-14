package com.acme.finance.spendctl.spendlimit.bundle;

public final class SpendLimitSnapshots {
    private SpendLimitSnapshots() {}

    /** Starts a spend limit snapshot in status proposed. */
    public static SpendLimitSnapshot newSpendLimitSnapshot(String code, String label) {
        return new SpendLimitSnapshot(
                code,
                label,
                "",
                0.0,
                "",
                0,
                "",
                0.0,
                "",
                "",
                0,
                SpendLimitSnapshotStatus.PROPOSED);
    }
}
