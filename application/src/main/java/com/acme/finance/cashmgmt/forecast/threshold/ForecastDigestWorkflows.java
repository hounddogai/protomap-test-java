package com.acme.finance.cashmgmt.forecast.threshold;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ForecastDigestWorkflows {
    private ForecastDigestWorkflows() {}

    public static ForecastDigestManager newForecastDigestManager(ForecastDigestStore store, Clock clock) {
        return new ForecastDigestManager(
                store,
                ForecastDigestRules.defaultForecastDigestValidator(),
                clock,
                new ArrayList<>(),
                ForecastDigestEngines.defaultForecastDigestEngine());
    }
}
