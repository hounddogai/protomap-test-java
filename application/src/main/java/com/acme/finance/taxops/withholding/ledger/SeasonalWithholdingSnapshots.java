package com.acme.finance.taxops.withholding.ledger;

public final class SeasonalWithholdingSnapshots {
    private SeasonalWithholdingSnapshots() {}

    /** Starts a seasonal withholding snapshot in status idle. */
    public static SeasonalWithholdingSnapshot newSeasonalWithholdingSnapshot(String code, String title) {
        return new SeasonalWithholdingSnapshot(
                code,
                title,
                0,
                0.0,
                0.0,
                0,
                0,
                "",
                SeasonalWithholdingSnapshotStatus.IDLE);
    }
}
