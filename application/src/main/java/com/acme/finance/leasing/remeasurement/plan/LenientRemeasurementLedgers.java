package com.acme.finance.leasing.remeasurement.plan;

public final class LenientRemeasurementLedgers {
    private LenientRemeasurementLedgers() {}

    /** Starts a lenient remeasurement ledger in status draft. */
    public static LenientRemeasurementLedger newLenientRemeasurementLedger(String code, String label) {
        return new LenientRemeasurementLedger(
                code,
                label,
                false,
                "",
                0.0,
                0.0,
                0,
                0.0,
                "",
                LenientRemeasurementLedgerStatus.DRAFT);
    }
}
