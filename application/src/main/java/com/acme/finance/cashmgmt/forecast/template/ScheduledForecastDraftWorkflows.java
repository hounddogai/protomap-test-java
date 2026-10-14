package com.acme.finance.cashmgmt.forecast.template;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ScheduledForecastDraftWorkflows {
    private ScheduledForecastDraftWorkflows() {}

    public static ScheduledForecastDraftManager newScheduledForecastDraftManager(ScheduledForecastDraftStore store, Clock clock) {
        return new ScheduledForecastDraftManager(
                store,
                ScheduledForecastDraftRules.defaultScheduledForecastDraftValidator(),
                clock,
                new ArrayList<>(),
                ScheduledForecastDraftEngines.defaultScheduledForecastDraftEngine());
    }
}
