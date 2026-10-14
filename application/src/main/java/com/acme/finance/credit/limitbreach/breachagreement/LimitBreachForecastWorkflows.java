package com.acme.finance.credit.limitbreach.breachagreement;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LimitBreachForecastWorkflows {
    private LimitBreachForecastWorkflows() {}

    public static LimitBreachForecastService newLimitBreachForecastService(LimitBreachForecastStore store, Clock clock) {
        return new LimitBreachForecastService(
                store,
                LimitBreachForecastRules.defaultLimitBreachForecastValidator(),
                clock,
                new ArrayList<>(),
                LimitBreachForecastEngines.defaultLimitBreachForecastEngine());
    }
}
