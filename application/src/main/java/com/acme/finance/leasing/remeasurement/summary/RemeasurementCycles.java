package com.acme.finance.leasing.remeasurement.summary;

import java.util.ArrayList;

public final class RemeasurementCycles {
    private RemeasurementCycles() {}

    /** Starts a remeasurement cycle in status proposed. */
    public static RemeasurementCycle newRemeasurementCycle(String code, String name) {
        return new RemeasurementCycle(
                code,
                name,
                0.0,
                new ArrayList<>(),
                0.0,
                "",
                "",
                0,
                0.0,
                0.0,
                "",
                RemeasurementCycleStatus.PROPOSED);
    }
}
