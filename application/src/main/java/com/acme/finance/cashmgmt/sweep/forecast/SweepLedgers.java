package com.acme.finance.cashmgmt.sweep.forecast;

public final class SweepLedgers {
    private SweepLedgers() {}

    /** Starts a sweep ledger in status requested. */
    public static SweepLedger newSweepLedger(String code, String label) {
        return new SweepLedger(code, label, "", 0.0, 0.0, SweepLedgerStatus.REQUESTED);
    }
}
