package com.acme.finance.investor.capitalcall.forecast;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class AdaptiveCapitalCallForecastWorkflows {
    private AdaptiveCapitalCallForecastWorkflows() {}

    public static AdaptiveCapitalCallForecastManager newAdaptiveCapitalCallForecastManager(AdaptiveCapitalCallForecastStore store, Clock clock, Registry flags) {
        return new AdaptiveCapitalCallForecastManager(
                store,
                AdaptiveCapitalCallForecastRules.defaultAdaptiveCapitalCallForecastValidator(),
                clock,
                new ArrayList<>(),
                AdaptiveCapitalCallForecastEngines.defaultAdaptiveCapitalCallForecastEngine(flags));
    }
}
