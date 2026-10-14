package com.acme.finance.regreport.filing.template;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class SeasonalFilingTierWorkflows {
    private SeasonalFilingTierWorkflows() {}

    public static SeasonalFilingTierCoordinator newSeasonalFilingTierCoordinator(SeasonalFilingTierStore store, Clock clock) {
        return new SeasonalFilingTierCoordinator(
                store,
                SeasonalFilingTierRules.defaultSeasonalFilingTierValidator(),
                clock,
                new ArrayList<>());
    }
}
