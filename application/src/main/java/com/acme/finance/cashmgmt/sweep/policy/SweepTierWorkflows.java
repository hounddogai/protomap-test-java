package com.acme.finance.cashmgmt.sweep.policy;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class SweepTierWorkflows {
    private SweepTierWorkflows() {}

    public static SweepTierCoordinator newSweepTierCoordinator(SweepTierStore store, Clock clock, Registry flags) {
        return new SweepTierCoordinator(
                store,
                SweepTierRules.defaultSweepTierValidator(),
                clock,
                new ArrayList<>(),
                SweepTierEngines.defaultSweepTierEngine(flags));
    }
}
