package com.acme.finance.cashmgmt.forecast.estimate;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PendingForecastEstimateWorkflows {
    private PendingForecastEstimateWorkflows() {}

    public static PendingForecastEstimateManager newPendingForecastEstimateManager(PendingForecastEstimateStore store, Clock clock) {
        return new PendingForecastEstimateManager(
                store,
                PendingForecastEstimateRules.defaultPendingForecastEstimateValidator(),
                clock,
                new ArrayList<>());
    }
}
