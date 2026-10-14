package com.acme.finance.regreport.filing.template;

public final class WeightedFilingSnapshots {
    private WeightedFilingSnapshots() {}

    /** Starts a weighted filing snapshot in status new. */
    public static WeightedFilingSnapshot newWeightedFilingSnapshot(String code, String title) {
        return new WeightedFilingSnapshot(code, title, false, 0.0, "", 0.0, "", "", WeightedFilingSnapshotStatus.NEW);
    }
}
