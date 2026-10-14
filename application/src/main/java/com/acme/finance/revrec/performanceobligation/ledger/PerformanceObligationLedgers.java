package com.acme.finance.revrec.performanceobligation.ledger;

public final class PerformanceObligationLedgers {
    private PerformanceObligationLedgers() {}

    /** Starts a performance obligation ledger in status created. */
    public static PerformanceObligationLedger newPerformanceObligationLedger(String code, String name) {
        return new PerformanceObligationLedger(code, name, "", "", "", 0, PerformanceObligationLedgerStatus.CREATED);
    }
}
