package com.acme.finance.cashmgmt.forecast.summary;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ForecastSummaryWorkflows {
    private ForecastSummaryWorkflows() {}

    public static ForecastSummaryWorkflow newForecastSummaryWorkflow(ForecastSummaryStore store, Clock clock) {
        return new ForecastSummaryWorkflow(
                store,
                ForecastSummaryRules.defaultForecastSummaryValidator(),
                clock,
                new ArrayList<>(),
                ForecastSummaryEngines.defaultForecastSummaryEngine());
    }
}
