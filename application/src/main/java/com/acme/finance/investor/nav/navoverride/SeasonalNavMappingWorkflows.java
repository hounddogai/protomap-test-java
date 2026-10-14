package com.acme.finance.investor.nav.navoverride;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class SeasonalNavMappingWorkflows {
    private SeasonalNavMappingWorkflows() {}

    public static SeasonalNavMappingManager newSeasonalNavMappingManager(SeasonalNavMappingStore store, Clock clock, Registry flags) {
        return new SeasonalNavMappingManager(
                store,
                SeasonalNavMappingRules.defaultSeasonalNavMappingValidator(),
                clock,
                new ArrayList<>(),
                SeasonalNavMappingEngines.defaultSeasonalNavMappingEngine(flags));
    }
}
