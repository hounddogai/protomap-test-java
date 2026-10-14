package com.acme.finance.taxops.withholding.withholdingrule;

public final class WithholdingSnapshots {
    private WithholdingSnapshots() {}

    /** Starts a withholding snapshot in status created. */
    public static WithholdingSnapshot newWithholdingSnapshot(String code, String title) {
        return new WithholdingSnapshot(
                code,
                title,
                0,
                0.0,
                "",
                "",
                "",
                "",
                0.0,
                0.0,
                0,
                WithholdingSnapshotStatus.CREATED);
    }
}
