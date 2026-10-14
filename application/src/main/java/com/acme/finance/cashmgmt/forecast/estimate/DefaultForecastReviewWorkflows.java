package com.acme.finance.cashmgmt.forecast.estimate;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class DefaultForecastReviewWorkflows {
    private DefaultForecastReviewWorkflows() {}

    public static DefaultForecastReviewDesk newDefaultForecastReviewDesk(DefaultForecastReviewStore store, Clock clock, Registry flags) {
        return new DefaultForecastReviewDesk(
                store,
                DefaultForecastReviewRules.defaultDefaultForecastReviewValidator(),
                clock,
                new ArrayList<>(),
                DefaultForecastReviewEngines.defaultDefaultForecastReviewEngine(flags));
    }
}
