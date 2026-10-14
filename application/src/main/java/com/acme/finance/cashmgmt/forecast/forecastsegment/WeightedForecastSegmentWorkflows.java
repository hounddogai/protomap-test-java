package com.acme.finance.cashmgmt.forecast.forecastsegment;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class WeightedForecastSegmentWorkflows {
    private WeightedForecastSegmentWorkflows() {}

    public static WeightedForecastSegmentManager newWeightedForecastSegmentManager(WeightedForecastSegmentStore store, Clock clock) {
        return new WeightedForecastSegmentManager(
                store,
                WeightedForecastSegmentRules.defaultWeightedForecastSegmentValidator(),
                clock,
                new ArrayList<>(),
                WeightedForecastSegmentEngines.defaultWeightedForecastSegmentEngine());
    }
}
