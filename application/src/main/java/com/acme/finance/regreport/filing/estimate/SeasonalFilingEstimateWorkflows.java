package com.acme.finance.regreport.filing.estimate;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class SeasonalFilingEstimateWorkflows {
    private SeasonalFilingEstimateWorkflows() {}

    public static SeasonalFilingEstimateManager newSeasonalFilingEstimateManager(SeasonalFilingEstimateStore store, Clock clock, Registry flags) {
        return new SeasonalFilingEstimateManager(
                store,
                SeasonalFilingEstimateRules.defaultSeasonalFilingEstimateValidator(),
                clock,
                new ArrayList<>(),
                SeasonalFilingEstimateEngines.defaultSeasonalFilingEstimateEngine(flags));
    }
}
