package com.acme.finance.cashmgmt.pool.notice;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class SeasonalPoolMetricWorkflows {
    private SeasonalPoolMetricWorkflows() {}

    public static SeasonalPoolMetricCoordinator newSeasonalPoolMetricCoordinator(SeasonalPoolMetricStore store, Clock clock) {
        return new SeasonalPoolMetricCoordinator(
                store,
                SeasonalPoolMetricRules.defaultSeasonalPoolMetricValidator(),
                clock,
                new ArrayList<>(),
                SeasonalPoolMetricEngines.defaultSeasonalPoolMetricEngine());
    }
}
