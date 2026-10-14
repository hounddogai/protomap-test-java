package com.acme.finance.cashmgmt.forecast.draft;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ForecastRollupWorkflows {
    private ForecastRollupWorkflows() {}

    public static ForecastRollupManager newForecastRollupManager(ForecastRollupStore store, Clock clock) {
        return new ForecastRollupManager(
                store,
                ForecastRollupRules.defaultForecastRollupValidator(),
                clock,
                new ArrayList<>());
    }
}
