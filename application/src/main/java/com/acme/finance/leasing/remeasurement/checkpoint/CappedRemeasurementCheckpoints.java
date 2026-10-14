package com.acme.finance.leasing.remeasurement.checkpoint;

import java.util.ArrayList;

public final class CappedRemeasurementCheckpoints {
    private CappedRemeasurementCheckpoints() {}

    /** Starts a capped remeasurement checkpoint in status open. */
    public static CappedRemeasurementCheckpoint newCappedRemeasurementCheckpoint(String code, String label) {
        return new CappedRemeasurementCheckpoint(
                code,
                label,
                new ArrayList<>(),
                0.0,
                0.0,
                CappedRemeasurementCheckpointStatus.OPEN);
    }
}
