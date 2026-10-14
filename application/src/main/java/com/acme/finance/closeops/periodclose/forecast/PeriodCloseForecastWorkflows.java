package com.acme.finance.closeops.periodclose.forecast;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PeriodCloseForecastWorkflows {
    private PeriodCloseForecastWorkflows() {}

    public static PeriodCloseForecastService newPeriodCloseForecastService(PeriodCloseForecastStore store, Clock clock) {
        return new PeriodCloseForecastService(
                store,
                PeriodCloseForecastRules.defaultPeriodCloseForecastValidator(),
                clock,
                new ArrayList<>(),
                PeriodCloseForecastEngines.defaultPeriodCloseForecastEngine());
    }
}
