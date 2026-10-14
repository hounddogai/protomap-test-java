package com.acme.finance.cashmgmt.forecast.forecastaudit;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PrimaryForecastReviewWorkflows {
    private PrimaryForecastReviewWorkflows() {}

    public static PrimaryForecastReviewWorkflow newPrimaryForecastReviewWorkflow(PrimaryForecastReviewStore store, Clock clock) {
        return new PrimaryForecastReviewWorkflow(
                store,
                PrimaryForecastReviewRules.defaultPrimaryForecastReviewValidator(),
                clock,
                new ArrayList<>());
    }
}
