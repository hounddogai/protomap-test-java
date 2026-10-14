package com.acme.finance.taxops.taxreturn.snapshot;

public final class RollingTaxReturnSnapshots {
    private RollingTaxReturnSnapshots() {}

    /** Starts a rolling tax return snapshot in status new. */
    public static RollingTaxReturnSnapshot newRollingTaxReturnSnapshot(String code, String label) {
        return new RollingTaxReturnSnapshot(
                code,
                label,
                0,
                "",
                0.0,
                "",
                0,
                "",
                0.0,
                RollingTaxReturnSnapshotStatus.NEW);
    }
}
