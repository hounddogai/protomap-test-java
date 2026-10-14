package com.acme.finance.cashmgmt.forecast.forecastsegment;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class DefaultForecastTierWorkflows {
    private DefaultForecastTierWorkflows() {}

    public static DefaultForecastTierManager newDefaultForecastTierManager(DefaultForecastTierStore store, Clock clock, Registry flags) {
        return new DefaultForecastTierManager(
                store,
                DefaultForecastTierRules.defaultDefaultForecastTierValidator(),
                clock,
                new ArrayList<>(),
                DefaultForecastTierEngines.defaultDefaultForecastTierEngine(flags));
    }
}
