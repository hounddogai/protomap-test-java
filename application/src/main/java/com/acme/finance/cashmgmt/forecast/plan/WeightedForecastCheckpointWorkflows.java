package com.acme.finance.cashmgmt.forecast.plan;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class WeightedForecastCheckpointWorkflows {
    private WeightedForecastCheckpointWorkflows() {}

    public static WeightedForecastCheckpointCoordinator newWeightedForecastCheckpointCoordinator(WeightedForecastCheckpointStore store, Clock clock, Registry flags) {
        return new WeightedForecastCheckpointCoordinator(
                store,
                WeightedForecastCheckpointRules.defaultWeightedForecastCheckpointValidator(),
                clock,
                new ArrayList<>(),
                WeightedForecastCheckpointEngines.defaultWeightedForecastCheckpointEngine(flags));
    }
}
