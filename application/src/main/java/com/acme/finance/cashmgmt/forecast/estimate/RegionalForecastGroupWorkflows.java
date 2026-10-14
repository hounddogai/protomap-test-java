package com.acme.finance.cashmgmt.forecast.estimate;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class RegionalForecastGroupWorkflows {
    private RegionalForecastGroupWorkflows() {}

    public static RegionalForecastGroupManager newRegionalForecastGroupManager(RegionalForecastGroupStore store, Clock clock, Registry flags) {
        return new RegionalForecastGroupManager(
                store,
                RegionalForecastGroupRules.defaultRegionalForecastGroupValidator(),
                clock,
                new ArrayList<>(),
                RegionalForecastGroupEngines.defaultRegionalForecastGroupEngine(flags));
    }
}
