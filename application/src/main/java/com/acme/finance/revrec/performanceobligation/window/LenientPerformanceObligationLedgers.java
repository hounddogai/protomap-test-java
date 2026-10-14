package com.acme.finance.revrec.performanceobligation.window;

public final class LenientPerformanceObligationLedgers {
    private LenientPerformanceObligationLedgers() {}

    /** Starts a lenient performance obligation ledger in status created. */
    public static LenientPerformanceObligationLedger newLenientPerformanceObligationLedger(String code, String label) {
        return new LenientPerformanceObligationLedger(
                code,
                label,
                0.0,
                0,
                "",
                0.0,
                LenientPerformanceObligationLedgerStatus.CREATED);
    }
}
