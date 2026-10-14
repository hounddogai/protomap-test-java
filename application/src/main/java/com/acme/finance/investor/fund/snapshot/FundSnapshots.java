package com.acme.finance.investor.fund.snapshot;

public final class FundSnapshots {
    private FundSnapshots() {}

    /** Starts a fund snapshot in status open. */
    public static FundSnapshot newFundSnapshot(String code, String label) {
        return new FundSnapshot(code, label, 0.0, 0, 0, 0, FundSnapshotStatus.OPEN);
    }
}
