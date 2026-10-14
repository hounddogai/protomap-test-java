package com.acme.finance.revrec.performanceobligation.obligationledger;

public final class GlobalPerformanceObligationLedgers {
    private GlobalPerformanceObligationLedgers() {}

    /** Starts a global performance obligation ledger in status planned. */
    public static GlobalPerformanceObligationLedger newGlobalPerformanceObligationLedger(String code, String title) {
        return new GlobalPerformanceObligationLedger(
                code,
                title,
                "",
                0.0,
                0,
                0,
                GlobalPerformanceObligationLedgerStatus.PLANNED);
    }
}
