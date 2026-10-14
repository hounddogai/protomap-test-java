package com.acme.finance.fpna.headcountplan.forecast;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class SeasonalHeadcountPlanForecastWorkflows {
    private SeasonalHeadcountPlanForecastWorkflows() {}

    public static SeasonalHeadcountPlanForecastService newSeasonalHeadcountPlanForecastService(SeasonalHeadcountPlanForecastStore store, Clock clock, Registry flags) {
        return new SeasonalHeadcountPlanForecastService(
                store,
                SeasonalHeadcountPlanForecastRules.defaultSeasonalHeadcountPlanForecastValidator(),
                clock,
                new ArrayList<>(),
                SeasonalHeadcountPlanForecastEngines.defaultSeasonalHeadcountPlanForecastEngine(flags));
    }
}
