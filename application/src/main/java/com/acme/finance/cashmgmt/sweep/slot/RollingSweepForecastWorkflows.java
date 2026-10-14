package com.acme.finance.cashmgmt.sweep.slot;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class RollingSweepForecastWorkflows {
    private RollingSweepForecastWorkflows() {}

    public static RollingSweepForecastCoordinator newRollingSweepForecastCoordinator(RollingSweepForecastStore store, Clock clock, Registry flags) {
        return new RollingSweepForecastCoordinator(
                store,
                RollingSweepForecastRules.defaultRollingSweepForecastValidator(),
                clock,
                new ArrayList<>(),
                RollingSweepForecastEngines.defaultRollingSweepForecastEngine(flags));
    }
}
