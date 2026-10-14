package com.acme.finance.credit.limitbreach.snapshot;

public final class LimitBreachSnapshots {
    private LimitBreachSnapshots() {}

    /** Starts a limit breach snapshot in status draft. */
    public static LimitBreachSnapshot newLimitBreachSnapshot(String code, String title) {
        return new LimitBreachSnapshot(code, title, 0, 0.0, "", "", 0.0, "", 0, "", LimitBreachSnapshotStatus.DRAFT);
    }
}
