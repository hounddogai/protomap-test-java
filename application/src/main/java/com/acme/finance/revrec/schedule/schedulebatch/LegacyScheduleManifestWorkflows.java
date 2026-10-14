package com.acme.finance.revrec.schedule.schedulebatch;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class LegacyScheduleManifestWorkflows {
    private LegacyScheduleManifestWorkflows() {}

    public static LegacyScheduleManifestCoordinator newLegacyScheduleManifestCoordinator(LegacyScheduleManifestStore store, Clock clock, Registry flags) {
        return new LegacyScheduleManifestCoordinator(
                store,
                LegacyScheduleManifestRules.defaultLegacyScheduleManifestValidator(),
                clock,
                new ArrayList<>(),
                LegacyScheduleManifestEngines.defaultLegacyScheduleManifestEngine(flags));
    }
}
