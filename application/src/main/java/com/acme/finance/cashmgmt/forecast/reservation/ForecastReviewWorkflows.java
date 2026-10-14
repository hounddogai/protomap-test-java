package com.acme.finance.cashmgmt.forecast.reservation;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ForecastReviewWorkflows {
    private ForecastReviewWorkflows() {}

    public static ForecastReviewCoordinator newForecastReviewCoordinator(ForecastReviewStore store, Clock clock) {
        return new ForecastReviewCoordinator(
                store,
                ForecastReviewRules.defaultForecastReviewValidator(),
                clock,
                new ArrayList<>(),
                ForecastReviewEngines.defaultForecastReviewEngine());
    }
}
