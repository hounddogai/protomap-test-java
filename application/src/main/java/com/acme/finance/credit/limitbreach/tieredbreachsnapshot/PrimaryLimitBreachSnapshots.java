package com.acme.finance.credit.limitbreach.tieredbreachsnapshot;

public final class PrimaryLimitBreachSnapshots {
    private PrimaryLimitBreachSnapshots() {}

    /** Starts a primary limit breach snapshot in status requested. */
    public static PrimaryLimitBreachSnapshot newPrimaryLimitBreachSnapshot(String code, String label) {
        return new PrimaryLimitBreachSnapshot(code, label, "", 0, "", PrimaryLimitBreachSnapshotStatus.REQUESTED);
    }
}
