package com.acme.finance.leasing.remeasurement.summary;

public final class PendingRemeasurementRollups {
    private PendingRemeasurementRollups() {}

    /** Starts a pending remeasurement rollup in status idle. */
    public static PendingRemeasurementRollup newPendingRemeasurementRollup(String code, String title) {
        return new PendingRemeasurementRollup(
                code,
                title,
                0.0,
                0,
                "",
                "",
                0.0,
                false,
                0,
                "",
                PendingRemeasurementRollupStatus.IDLE);
    }
}
