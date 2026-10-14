package com.acme.finance.cashmgmt.forecast.bundle;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ForecastItemWorkflows {
    private ForecastItemWorkflows() {}

    public static ForecastItemWorkflow newForecastItemWorkflow(ForecastItemStore store, Clock clock, Registry flags) {
        return new ForecastItemWorkflow(
                store,
                ForecastItemRules.defaultForecastItemValidator(),
                clock,
                new ArrayList<>(),
                ForecastItemEngines.defaultForecastItemEngine(flags));
    }
}
