package com.acme.finance.credit.rating.request;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RatingForecastWorkflows {
    private RatingForecastWorkflows() {}

    public static RatingForecastService newRatingForecastService(RatingForecastStore store, Clock clock) {
        return new RatingForecastService(
                store,
                RatingForecastRules.defaultRatingForecastValidator(),
                clock,
                new ArrayList<>());
    }
}
