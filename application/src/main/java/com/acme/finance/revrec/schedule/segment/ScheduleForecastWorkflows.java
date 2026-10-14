package com.acme.finance.revrec.schedule.segment;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ScheduleForecastWorkflows {
    private ScheduleForecastWorkflows() {}

    public static ScheduleForecastDesk newScheduleForecastDesk(ScheduleForecastStore store, Clock clock) {
        return new ScheduleForecastDesk(
                store,
                ScheduleForecastRules.defaultScheduleForecastValidator(),
                clock,
                new ArrayList<>());
    }
}
