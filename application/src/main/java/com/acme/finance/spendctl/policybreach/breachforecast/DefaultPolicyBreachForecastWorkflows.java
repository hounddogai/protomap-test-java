package com.acme.finance.spendctl.policybreach.breachforecast;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class DefaultPolicyBreachForecastWorkflows {
    private DefaultPolicyBreachForecastWorkflows() {}

    public static DefaultPolicyBreachForecastService newDefaultPolicyBreachForecastService(DefaultPolicyBreachForecastStore store, Clock clock) {
        return new DefaultPolicyBreachForecastService(
                store,
                DefaultPolicyBreachForecastRules.defaultDefaultPolicyBreachForecastValidator(),
                clock,
                new ArrayList<>(),
                DefaultPolicyBreachForecastEngines.defaultDefaultPolicyBreachForecastEngine());
    }
}
