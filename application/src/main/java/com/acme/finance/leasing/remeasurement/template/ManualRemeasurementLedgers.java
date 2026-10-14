package com.acme.finance.leasing.remeasurement.template;

public final class ManualRemeasurementLedgers {
    private ManualRemeasurementLedgers() {}

    /** Starts a manual remeasurement ledger in status requested. */
    public static ManualRemeasurementLedger newManualRemeasurementLedger(String code, String label) {
        return new ManualRemeasurementLedger(
                code,
                label,
                "",
                0.0,
                0,
                "",
                "",
                false,
                0.0,
                ManualRemeasurementLedgerStatus.REQUESTED);
    }
}
