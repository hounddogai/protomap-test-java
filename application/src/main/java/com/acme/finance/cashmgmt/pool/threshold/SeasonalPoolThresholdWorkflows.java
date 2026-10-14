package com.acme.finance.cashmgmt.pool.threshold;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class SeasonalPoolThresholdWorkflows {
    private SeasonalPoolThresholdWorkflows() {}

    public static SeasonalPoolThresholdService newSeasonalPoolThresholdService(SeasonalPoolThresholdStore store, Clock clock) {
        return new SeasonalPoolThresholdService(
                store,
                SeasonalPoolThresholdRules.defaultSeasonalPoolThresholdValidator(),
                clock,
                new ArrayList<>());
    }
}
