package com.acme.finance.cashmgmt.liquidity.liquidityprofile;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class TieredLiquidityBudgetWorkflows {
    private TieredLiquidityBudgetWorkflows() {}

    public static TieredLiquidityBudgetService newTieredLiquidityBudgetService(TieredLiquidityBudgetStore store, Clock clock) {
        return new TieredLiquidityBudgetService(
                store,
                TieredLiquidityBudgetRules.defaultTieredLiquidityBudgetValidator(),
                clock,
                new ArrayList<>());
    }
}
