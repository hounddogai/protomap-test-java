package com.acme.finance.cashmgmt.sweep.rollup;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class SweepRollupWorkflows {
    private SweepRollupWorkflows() {}

    public static SweepRollupCoordinator newSweepRollupCoordinator(SweepRollupStore store, Clock clock, Registry flags) {
        return new SweepRollupCoordinator(
                store,
                SweepRollupRules.defaultSweepRollupValidator(),
                clock,
                new ArrayList<>(),
                SweepRollupEngines.defaultSweepRollupEngine(flags));
    }
}
