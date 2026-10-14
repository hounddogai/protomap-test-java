package com.acme.finance.leasing.remeasurement.claim;

public final class FallbackRemeasurementRollups {
    private FallbackRemeasurementRollups() {}

    /** Starts a fallback remeasurement rollup in status new. */
    public static FallbackRemeasurementRollup newFallbackRemeasurementRollup(String code, String name) {
        return new FallbackRemeasurementRollup(
                code,
                name,
                "",
                0.0,
                0,
                0.0,
                0,
                0.0,
                FallbackRemeasurementRollupStatus.NEW);
    }
}
