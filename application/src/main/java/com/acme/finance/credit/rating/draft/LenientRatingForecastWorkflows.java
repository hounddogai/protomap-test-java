package com.acme.finance.credit.rating.draft;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LenientRatingForecastWorkflows {
    private LenientRatingForecastWorkflows() {}

    public static LenientRatingForecastService newLenientRatingForecastService(LenientRatingForecastStore store, Clock clock) {
        return new LenientRatingForecastService(
                store,
                LenientRatingForecastRules.defaultLenientRatingForecastValidator(),
                clock,
                new ArrayList<>());
    }
}
