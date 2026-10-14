package com.acme.finance.cashmgmt.bankstatement.variance;

public final class WeightedBankStatementSnapshots {
    private WeightedBankStatementSnapshots() {}

    /** Starts a weighted bank statement snapshot in status created. */
    public static WeightedBankStatementSnapshot newWeightedBankStatementSnapshot(String code, String label) {
        return new WeightedBankStatementSnapshot(code, label, 0, "", 0, WeightedBankStatementSnapshotStatus.CREATED);
    }
}
