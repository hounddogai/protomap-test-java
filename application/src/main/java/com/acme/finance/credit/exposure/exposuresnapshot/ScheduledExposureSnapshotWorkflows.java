package com.acme.finance.credit.exposure.exposuresnapshot;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ScheduledExposureSnapshotWorkflows {
    private ScheduledExposureSnapshotWorkflows() {}

    public static ScheduledExposureSnapshotManager newScheduledExposureSnapshotManager(ScheduledExposureSnapshotStore store, Clock clock, Registry flags) {
        return new ScheduledExposureSnapshotManager(
                store,
                ScheduledExposureSnapshotRules.defaultScheduledExposureSnapshotValidator(),
                clock,
                new ArrayList<>(),
                ScheduledExposureSnapshotEngines.defaultScheduledExposureSnapshotEngine(flags));
    }
}
