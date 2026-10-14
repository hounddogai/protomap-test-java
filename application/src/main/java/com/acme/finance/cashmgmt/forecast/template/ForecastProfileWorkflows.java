package com.acme.finance.cashmgmt.forecast.template;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ForecastProfileWorkflows {
    private ForecastProfileWorkflows() {}

    public static ForecastProfileCoordinator newForecastProfileCoordinator(ForecastProfileStore store, Clock clock) {
        return new ForecastProfileCoordinator(
                store,
                ForecastProfileRules.defaultForecastProfileValidator(),
                clock,
                new ArrayList<>());
    }
}
