package com.acme.finance.credit.exposure.snapshot;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ExposureSnapshotWorkflows {
    private ExposureSnapshotWorkflows() {}

    public static ExposureSnapshotCoordinator newExposureSnapshotCoordinator(ExposureSnapshotStore store, Clock clock, Registry flags) {
        return new ExposureSnapshotCoordinator(
                store,
                ExposureSnapshotRules.defaultExposureSnapshotValidator(),
                clock,
                new ArrayList<>(),
                ExposureSnapshotEngines.defaultExposureSnapshotEngine(flags));
    }
}
