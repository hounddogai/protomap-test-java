package com.acme.finance.investor.capitalcall.tier;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CapitalCallForecastWorkflows {
    private CapitalCallForecastWorkflows() {}

    public static CapitalCallForecastService newCapitalCallForecastService(CapitalCallForecastStore store, Clock clock) {
        return new CapitalCallForecastService(
                store,
                CapitalCallForecastRules.defaultCapitalCallForecastValidator(),
                clock,
                new ArrayList<>(),
                CapitalCallForecastEngines.defaultCapitalCallForecastEngine());
    }
}
