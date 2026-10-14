package com.acme.finance.cashmgmt.liquidity.quota;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class TieredLiquidityScoreWorkflows {
    private TieredLiquidityScoreWorkflows() {}

    public static TieredLiquidityScoreWorkflow newTieredLiquidityScoreWorkflow(TieredLiquidityScoreStore store, Clock clock) {
        return new TieredLiquidityScoreWorkflow(
                store,
                TieredLiquidityScoreRules.defaultTieredLiquidityScoreValidator(),
                clock,
                new ArrayList<>(),
                TieredLiquidityScoreEngines.defaultTieredLiquidityScoreEngine());
    }
}
