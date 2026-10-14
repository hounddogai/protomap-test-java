package com.acme.finance.revrec.schedule.segment;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ScheduleManifestWorkflows {
    private ScheduleManifestWorkflows() {}

    public static ScheduleManifestManager newScheduleManifestManager(ScheduleManifestStore store, Clock clock) {
        return new ScheduleManifestManager(
                store,
                ScheduleManifestRules.defaultScheduleManifestValidator(),
                clock,
                new ArrayList<>(),
                ScheduleManifestEngines.defaultScheduleManifestEngine());
    }
}
