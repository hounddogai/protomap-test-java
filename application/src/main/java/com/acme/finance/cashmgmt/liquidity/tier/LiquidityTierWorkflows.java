package com.acme.finance.cashmgmt.liquidity.tier;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class LiquidityTierWorkflows {
    private LiquidityTierWorkflows() {}

    public static LiquidityTierWorkflow newLiquidityTierWorkflow(LiquidityTierStore store, Clock clock, Registry flags) {
        return new LiquidityTierWorkflow(
                store,
                LiquidityTierRules.defaultLiquidityTierValidator(),
                clock,
                new ArrayList<>(),
                LiquidityTierEngines.defaultLiquidityTierEngine(flags));
    }
}
