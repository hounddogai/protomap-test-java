package com.acme.finance.revrec.performanceobligation.ledger;

public final class PendingPerformanceObligationEntries {
    private PendingPerformanceObligationEntries() {}

    /** Starts a pending performance obligation entry in status requested. */
    public static PendingPerformanceObligationEntry newPendingPerformanceObligationEntry(String code, String name) {
        return new PendingPerformanceObligationEntry(
                code,
                name,
                0,
                "",
                "",
                "",
                0.0,
                PendingPerformanceObligationEntryStatus.REQUESTED);
    }
}
