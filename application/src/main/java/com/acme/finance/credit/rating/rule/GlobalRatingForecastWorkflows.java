package com.acme.finance.credit.rating.rule;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class GlobalRatingForecastWorkflows {
    private GlobalRatingForecastWorkflows() {}

    public static GlobalRatingForecastDesk newGlobalRatingForecastDesk(GlobalRatingForecastStore store, Clock clock) {
        return new GlobalRatingForecastDesk(
                store,
                GlobalRatingForecastRules.defaultGlobalRatingForecastValidator(),
                clock,
                new ArrayList<>());
    }
}
