package com.acme.finance.cashmgmt.liquidity.entry;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class SeasonalLiquidityMetricWorkflows {
    private SeasonalLiquidityMetricWorkflows() {}

    public static SeasonalLiquidityMetricManager newSeasonalLiquidityMetricManager(SeasonalLiquidityMetricStore store, Clock clock) {
        return new SeasonalLiquidityMetricManager(
                store,
                SeasonalLiquidityMetricRules.defaultSeasonalLiquidityMetricValidator(),
                clock,
                new ArrayList<>());
    }
}
