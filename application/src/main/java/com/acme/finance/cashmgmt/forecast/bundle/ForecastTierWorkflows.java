package com.acme.finance.cashmgmt.forecast.bundle;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ForecastTierWorkflows {
    private ForecastTierWorkflows() {}

    public static ForecastTierService newForecastTierService(ForecastTierStore store, Clock clock) {
        return new ForecastTierService(
                store,
                ForecastTierRules.defaultForecastTierValidator(),
                clock,
                new ArrayList<>(),
                ForecastTierEngines.defaultForecastTierEngine());
    }
}
