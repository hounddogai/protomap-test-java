package com.acme.finance.leasing.amortization.rule;

public final class TieredAmortizationSnapshots {
    private TieredAmortizationSnapshots() {}

    /** Starts a tiered amortization snapshot in status proposed. */
    public static TieredAmortizationSnapshot newTieredAmortizationSnapshot(String code, String name) {
        return new TieredAmortizationSnapshot(code, name, 0, 0.0, 0.0, TieredAmortizationSnapshotStatus.PROPOSED);
    }
}
