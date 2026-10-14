package com.acme.finance.leasing.remeasurement.remeasurementsummary;

public final class RollingRemeasurementCheckpoints {
    private RollingRemeasurementCheckpoints() {}

    /** Starts a rolling remeasurement checkpoint in status requested. */
    public static RollingRemeasurementCheckpoint newRollingRemeasurementCheckpoint(String code, String title) {
        return new RollingRemeasurementCheckpoint(
                code,
                title,
                0.0,
                "",
                0.0,
                0.0,
                RollingRemeasurementCheckpointStatus.REQUESTED);
    }
}
