package com.acme.finance.cashmgmt.liquidity.entry;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class SeasonalLiquidityAuditWorkflows {
    private SeasonalLiquidityAuditWorkflows() {}

    public static SeasonalLiquidityAuditCoordinator newSeasonalLiquidityAuditCoordinator(SeasonalLiquidityAuditStore store, Clock clock) {
        return new SeasonalLiquidityAuditCoordinator(
                store,
                SeasonalLiquidityAuditRules.defaultSeasonalLiquidityAuditValidator(),
                clock,
                new ArrayList<>());
    }
}
