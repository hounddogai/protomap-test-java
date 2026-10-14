package com.acme.finance.cashmgmt.forecast.draft;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ForecastGroupWorkflows {
    private ForecastGroupWorkflows() {}

    public static ForecastGroupWorkflow newForecastGroupWorkflow(ForecastGroupStore store, Clock clock, Registry flags) {
        return new ForecastGroupWorkflow(
                store,
                ForecastGroupRules.defaultForecastGroupValidator(),
                clock,
                new ArrayList<>(),
                ForecastGroupEngines.defaultForecastGroupEngine(flags));
    }
}
