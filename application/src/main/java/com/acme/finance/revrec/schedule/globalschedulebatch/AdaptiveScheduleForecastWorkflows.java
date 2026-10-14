package com.acme.finance.revrec.schedule.globalschedulebatch;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AdaptiveScheduleForecastWorkflows {
    private AdaptiveScheduleForecastWorkflows() {}

    public static AdaptiveScheduleForecastWorkflow newAdaptiveScheduleForecastWorkflow(AdaptiveScheduleForecastStore store, Clock clock) {
        return new AdaptiveScheduleForecastWorkflow(
                store,
                AdaptiveScheduleForecastRules.defaultAdaptiveScheduleForecastValidator(),
                clock,
                new ArrayList<>());
    }
}
