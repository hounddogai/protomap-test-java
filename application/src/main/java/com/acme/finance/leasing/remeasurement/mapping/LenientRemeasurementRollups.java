package com.acme.finance.leasing.remeasurement.mapping;

public final class LenientRemeasurementRollups {
    private LenientRemeasurementRollups() {}

    /** Starts a lenient remeasurement rollup in status open. */
    public static LenientRemeasurementRollup newLenientRemeasurementRollup(String code, String label) {
        return new LenientRemeasurementRollup(
                code,
                label,
                0,
                false,
                0,
                "",
                0.0,
                0.0,
                false,
                LenientRemeasurementRollupStatus.OPEN);
    }
}
