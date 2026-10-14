package com.acme.finance.cashmgmt.forecast.slot;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ForecastRuleWorkflows {
    private ForecastRuleWorkflows() {}

    public static ForecastRuleCoordinator newForecastRuleCoordinator(ForecastRuleStore store, Clock clock) {
        return new ForecastRuleCoordinator(
                store,
                ForecastRuleRules.defaultForecastRuleValidator(),
                clock,
                new ArrayList<>());
    }
}
