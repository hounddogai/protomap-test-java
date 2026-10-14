package com.acme.finance.revrec.performanceobligation.entry;

public final class PerformanceObligationEntries {
    private PerformanceObligationEntries() {}

    /** Starts a performance obligation entry in status created. */
    public static PerformanceObligationEntry newPerformanceObligationEntry(String code, String name) {
        return new PerformanceObligationEntry(
                code,
                name,
                false,
                "",
                0.0,
                0,
                0.0,
                PerformanceObligationEntryStatus.CREATED);
    }
}
