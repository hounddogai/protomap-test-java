package com.acme.finance.credit.limitbreach.preference;

public final class RegionalLimitBreachSnapshots {
    private RegionalLimitBreachSnapshots() {}

    /** Starts a regional limit breach snapshot in status draft. */
    public static RegionalLimitBreachSnapshot newRegionalLimitBreachSnapshot(String code, String label) {
        return new RegionalLimitBreachSnapshot(
                code,
                label,
                "",
                0,
                0.0,
                0,
                0.0,
                0.0,
                0.0,
                RegionalLimitBreachSnapshotStatus.DRAFT);
    }
}
