package com.acme.finance.closeops.accrual.rule;

public final class WeightedAccrualSnapshots {
    private WeightedAccrualSnapshots() {}

    /** Starts a weighted accrual snapshot in status planned. */
    public static WeightedAccrualSnapshot newWeightedAccrualSnapshot(String code, String label) {
        return new WeightedAccrualSnapshot(
                code,
                label,
                0.0,
                "",
                0.0,
                0.0,
                0.0,
                "",
                "",
                "",
                WeightedAccrualSnapshotStatus.PLANNED);
    }
}
