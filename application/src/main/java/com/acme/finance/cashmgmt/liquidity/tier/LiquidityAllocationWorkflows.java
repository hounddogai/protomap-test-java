package com.acme.finance.cashmgmt.liquidity.tier;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LiquidityAllocationWorkflows {
    private LiquidityAllocationWorkflows() {}

    public static LiquidityAllocationCoordinator newLiquidityAllocationCoordinator(LiquidityAllocationStore store, Clock clock) {
        return new LiquidityAllocationCoordinator(
                store,
                LiquidityAllocationRules.defaultLiquidityAllocationValidator(),
                clock,
                new ArrayList<>());
    }
}
