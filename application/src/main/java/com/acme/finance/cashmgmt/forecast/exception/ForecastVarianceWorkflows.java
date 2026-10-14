package com.acme.finance.cashmgmt.forecast.exception;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ForecastVarianceWorkflows {
    private ForecastVarianceWorkflows() {}

    public static ForecastVarianceDesk newForecastVarianceDesk(ForecastVarianceStore store, Clock clock, Registry flags) {
        return new ForecastVarianceDesk(
                store,
                ForecastVarianceRules.defaultForecastVarianceValidator(),
                clock,
                new ArrayList<>(),
                ForecastVarianceEngines.defaultForecastVarianceEngine(flags));
    }
}
