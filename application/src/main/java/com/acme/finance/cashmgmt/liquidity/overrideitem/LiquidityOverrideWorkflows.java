package com.acme.finance.cashmgmt.liquidity.overrideitem;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class LiquidityOverrideWorkflows {
    private LiquidityOverrideWorkflows() {}

    public static LiquidityOverrideService newLiquidityOverrideService(LiquidityOverrideStore store, Clock clock, Registry flags) {
        return new LiquidityOverrideService(
                store,
                LiquidityOverrideRules.defaultLiquidityOverrideValidator(),
                clock,
                new ArrayList<>(),
                LiquidityOverrideEngines.defaultLiquidityOverrideEngine(flags));
    }
}
