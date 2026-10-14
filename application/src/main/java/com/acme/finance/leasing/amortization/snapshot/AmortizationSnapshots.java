package com.acme.finance.leasing.amortization.snapshot;

public final class AmortizationSnapshots {
    private AmortizationSnapshots() {}

    /** Starts a amortization snapshot in status new. */
    public static AmortizationSnapshot newAmortizationSnapshot(String code, String label) {
        return new AmortizationSnapshot(code, label, "", 0.0, 0, AmortizationSnapshotStatus.NEW);
    }
}
