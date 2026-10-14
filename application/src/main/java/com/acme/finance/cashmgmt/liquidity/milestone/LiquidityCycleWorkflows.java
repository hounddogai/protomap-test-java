package com.acme.finance.cashmgmt.liquidity.milestone;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class LiquidityCycleWorkflows {
    private LiquidityCycleWorkflows() {}

    public static LiquidityCycleCoordinator newLiquidityCycleCoordinator(LiquidityCycleStore store, Clock clock, Registry flags) {
        return new LiquidityCycleCoordinator(
                store,
                LiquidityCycleRules.defaultLiquidityCycleValidator(),
                clock,
                new ArrayList<>(),
                LiquidityCycleEngines.defaultLiquidityCycleEngine(flags));
    }
}
