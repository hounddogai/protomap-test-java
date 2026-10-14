package com.acme.finance.cashmgmt.liquidity.profile;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LiquidityExceptionWorkflows {
    private LiquidityExceptionWorkflows() {}

    public static LiquidityExceptionCoordinator newLiquidityExceptionCoordinator(LiquidityExceptionStore store, Clock clock) {
        return new LiquidityExceptionCoordinator(
                store,
                LiquidityExceptionRules.defaultLiquidityExceptionValidator(),
                clock,
                new ArrayList<>(),
                LiquidityExceptionEngines.defaultLiquidityExceptionEngine());
    }
}
