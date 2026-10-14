package com.acme.finance.investor.distribution.profile;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ScheduledDistributionForecastWorkflows {
    private ScheduledDistributionForecastWorkflows() {}

    public static ScheduledDistributionForecastCoordinator newScheduledDistributionForecastCoordinator(ScheduledDistributionForecastStore store, Clock clock, Registry flags) {
        return new ScheduledDistributionForecastCoordinator(
                store,
                ScheduledDistributionForecastRules.defaultScheduledDistributionForecastValidator(),
                clock,
                new ArrayList<>(),
                ScheduledDistributionForecastEngines.defaultScheduledDistributionForecastEngine(flags));
    }
}
