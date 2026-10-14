package com.acme.finance.cashmgmt.forecast.bundle;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ForecastBundleWorkflows {
    private ForecastBundleWorkflows() {}

    public static ForecastBundleService newForecastBundleService(ForecastBundleStore store, Clock clock) {
        return new ForecastBundleService(
                store,
                ForecastBundleRules.defaultForecastBundleValidator(),
                clock,
                new ArrayList<>());
    }
}
