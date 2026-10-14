package com.acme.finance.leasing.remeasurement.mapping;

import java.util.HashMap;

public final class RemeasurementCheckpoints {
    private RemeasurementCheckpoints() {}

    /** Starts a remeasurement checkpoint in status requested. */
    public static RemeasurementCheckpoint newRemeasurementCheckpoint(String code, String title) {
        return new RemeasurementCheckpoint(
                code,
                title,
                0,
                new HashMap<>(),
                0,
                "",
                0,
                "",
                RemeasurementCheckpointStatus.REQUESTED);
    }
}
