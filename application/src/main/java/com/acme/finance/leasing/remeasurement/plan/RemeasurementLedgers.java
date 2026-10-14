package com.acme.finance.leasing.remeasurement.plan;

public final class RemeasurementLedgers {
    private RemeasurementLedgers() {}

    /** Starts a remeasurement ledger in status new. */
    public static RemeasurementLedger newRemeasurementLedger(String code, String title) {
        return new RemeasurementLedger(code, title, "", "", "", 0.0, "", 0, 0.0, RemeasurementLedgerStatus.NEW);
    }
}
