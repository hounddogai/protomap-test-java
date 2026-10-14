package com.acme.finance.revrec.performanceobligation.obligationentry;

public final class FallbackPerformanceObligationEntries {
    private FallbackPerformanceObligationEntries() {}

    /** Starts a fallback performance obligation entry in status planned. */
    public static FallbackPerformanceObligationEntry newFallbackPerformanceObligationEntry(String code, String label) {
        return new FallbackPerformanceObligationEntry(
                code,
                label,
                "",
                "",
                0,
                0.0,
                0.0,
                FallbackPerformanceObligationEntryStatus.PLANNED);
    }
}
