package com.acme.finance.credit.limitbreach.breachsnapshot;

public final class ManualLimitBreachSnapshots {
    private ManualLimitBreachSnapshots() {}

    /** Starts a manual limit breach snapshot in status planned. */
    public static ManualLimitBreachSnapshot newManualLimitBreachSnapshot(String code, String title) {
        return new ManualLimitBreachSnapshot(code, title, 0, 0.0, false, "", ManualLimitBreachSnapshotStatus.PLANNED);
    }
}
