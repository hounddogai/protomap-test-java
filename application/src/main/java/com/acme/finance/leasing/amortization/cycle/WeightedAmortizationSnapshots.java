package com.acme.finance.leasing.amortization.cycle;

public final class WeightedAmortizationSnapshots {
    private WeightedAmortizationSnapshots() {}

    /** Starts a weighted amortization snapshot in status requested. */
    public static WeightedAmortizationSnapshot newWeightedAmortizationSnapshot(String code, String name) {
        return new WeightedAmortizationSnapshot(code, name, 0, "", false, WeightedAmortizationSnapshotStatus.REQUESTED);
    }
}
