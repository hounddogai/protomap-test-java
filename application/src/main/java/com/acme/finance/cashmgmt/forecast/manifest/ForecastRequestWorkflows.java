package com.acme.finance.cashmgmt.forecast.manifest;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ForecastRequestWorkflows {
    private ForecastRequestWorkflows() {}

    public static ForecastRequestWorkflow newForecastRequestWorkflow(ForecastRequestStore store, Clock clock) {
        return new ForecastRequestWorkflow(
                store,
                ForecastRequestRules.defaultForecastRequestValidator(),
                clock,
                new ArrayList<>());
    }
}
