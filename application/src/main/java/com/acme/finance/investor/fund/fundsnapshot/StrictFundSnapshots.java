package com.acme.finance.investor.fund.fundsnapshot;

public final class StrictFundSnapshots {
    private StrictFundSnapshots() {}

    /** Starts a strict fund snapshot in status idle. */
    public static StrictFundSnapshot newStrictFundSnapshot(String code, String title) {
        return new StrictFundSnapshot(code, title, 0.0, 0, 0, "", StrictFundSnapshotStatus.IDLE);
    }
}
