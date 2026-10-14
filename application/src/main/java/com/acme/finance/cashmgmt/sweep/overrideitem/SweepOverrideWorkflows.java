package com.acme.finance.cashmgmt.sweep.overrideitem;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class SweepOverrideWorkflows {
    private SweepOverrideWorkflows() {}

    public static SweepOverrideCoordinator newSweepOverrideCoordinator(SweepOverrideStore store, Clock clock) {
        return new SweepOverrideCoordinator(
                store,
                SweepOverrideRules.defaultSweepOverrideValidator(),
                clock,
                new ArrayList<>(),
                SweepOverrideEngines.defaultSweepOverrideEngine());
    }
}
