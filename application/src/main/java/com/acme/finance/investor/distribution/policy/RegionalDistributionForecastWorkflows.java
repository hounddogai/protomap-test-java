package com.acme.finance.investor.distribution.policy;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RegionalDistributionForecastWorkflows {
    private RegionalDistributionForecastWorkflows() {}

    public static RegionalDistributionForecastService newRegionalDistributionForecastService(RegionalDistributionForecastStore store, Clock clock) {
        return new RegionalDistributionForecastService(
                store,
                RegionalDistributionForecastRules.defaultRegionalDistributionForecastValidator(),
                clock,
                new ArrayList<>(),
                RegionalDistributionForecastEngines.defaultRegionalDistributionForecastEngine());
    }
}
