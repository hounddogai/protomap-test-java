package com.acme.finance.cashmgmt.sweep.manifest;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class SweepManifestWorkflows {
    private SweepManifestWorkflows() {}

    public static SweepManifestManager newSweepManifestManager(SweepManifestStore store, Clock clock, Registry flags) {
        return new SweepManifestManager(
                store,
                SweepManifestRules.defaultSweepManifestValidator(),
                clock,
                new ArrayList<>(),
                SweepManifestEngines.defaultSweepManifestEngine(flags));
    }
}
