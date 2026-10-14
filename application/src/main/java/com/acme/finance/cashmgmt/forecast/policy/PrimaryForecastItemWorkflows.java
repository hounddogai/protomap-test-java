package com.acme.finance.cashmgmt.forecast.policy;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PrimaryForecastItemWorkflows {
    private PrimaryForecastItemWorkflows() {}

    public static PrimaryForecastItemDesk newPrimaryForecastItemDesk(PrimaryForecastItemStore store, Clock clock) {
        return new PrimaryForecastItemDesk(
                store,
                PrimaryForecastItemRules.defaultPrimaryForecastItemValidator(),
                clock,
                new ArrayList<>());
    }
}
