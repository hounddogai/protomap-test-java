package com.acme.finance.leasing.remeasurement.rollup;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RemeasurementSnapshotWorkflows {
    private RemeasurementSnapshotWorkflows() {}

    public static RemeasurementSnapshotCoordinator newRemeasurementSnapshotCoordinator(RemeasurementSnapshotStore store, Clock clock) {
        return new RemeasurementSnapshotCoordinator(
                store,
                RemeasurementSnapshotRules.defaultRemeasurementSnapshotValidator(),
                clock,
                new ArrayList<>());
    }
}
