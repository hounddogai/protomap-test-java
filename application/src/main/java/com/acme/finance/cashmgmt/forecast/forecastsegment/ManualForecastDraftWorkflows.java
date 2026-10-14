package com.acme.finance.cashmgmt.forecast.forecastsegment;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ManualForecastDraftWorkflows {
    private ManualForecastDraftWorkflows() {}

    public static ManualForecastDraftCoordinator newManualForecastDraftCoordinator(ManualForecastDraftStore store, Clock clock, Registry flags) {
        return new ManualForecastDraftCoordinator(
                store,
                ManualForecastDraftRules.defaultManualForecastDraftValidator(),
                clock,
                new ArrayList<>(),
                ManualForecastDraftEngines.defaultManualForecastDraftEngine(flags));
    }
}
