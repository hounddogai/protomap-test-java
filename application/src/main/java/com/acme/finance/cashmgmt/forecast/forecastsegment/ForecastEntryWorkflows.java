package com.acme.finance.cashmgmt.forecast.forecastsegment;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ForecastEntryWorkflows {
    private ForecastEntryWorkflows() {}

    public static ForecastEntryWorkflow newForecastEntryWorkflow(ForecastEntryStore store, Clock clock) {
        return new ForecastEntryWorkflow(
                store,
                ForecastEntryRules.defaultForecastEntryValidator(),
                clock,
                new ArrayList<>());
    }
}
