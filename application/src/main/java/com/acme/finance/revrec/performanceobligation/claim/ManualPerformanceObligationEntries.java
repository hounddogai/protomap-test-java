package com.acme.finance.revrec.performanceobligation.claim;

public final class ManualPerformanceObligationEntries {
    private ManualPerformanceObligationEntries() {}

    /** Starts a manual performance obligation entry in status requested. */
    public static ManualPerformanceObligationEntry newManualPerformanceObligationEntry(String code, String label) {
        return new ManualPerformanceObligationEntry(
                code,
                label,
                "",
                "",
                0,
                0,
                ManualPerformanceObligationEntryStatus.REQUESTED);
    }
}
