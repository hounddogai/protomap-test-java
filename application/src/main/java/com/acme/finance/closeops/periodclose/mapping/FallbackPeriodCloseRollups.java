package com.acme.finance.closeops.periodclose.mapping;

public final class FallbackPeriodCloseRollups {
    private FallbackPeriodCloseRollups() {}

    /** Starts a fallback period close rollup in status new. */
    public static FallbackPeriodCloseRollup newFallbackPeriodCloseRollup(String code, String label) {
        return new FallbackPeriodCloseRollup(
                code,
                label,
                0.0,
                false,
                0.0,
                0,
                "",
                "",
                0.0,
                "",
                "",
                FallbackPeriodCloseRollupStatus.NEW);
    }
}
