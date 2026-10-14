package com.acme.finance.closeops.periodclose.closeestimate;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class SeasonalPeriodCloseBatchWorkflows {
    private SeasonalPeriodCloseBatchWorkflows() {}

    public static SeasonalPeriodCloseBatchDesk newSeasonalPeriodCloseBatchDesk(SeasonalPeriodCloseBatchStore store, Clock clock) {
        return new SeasonalPeriodCloseBatchDesk(
                store,
                SeasonalPeriodCloseBatchRules.defaultSeasonalPeriodCloseBatchValidator(),
                clock,
                new ArrayList<>(),
                SeasonalPeriodCloseBatchEngines.defaultSeasonalPeriodCloseBatchEngine());
    }
}
