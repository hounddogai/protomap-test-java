package com.acme.finance.cashmgmt.liquidity.digest;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class LiquiditySegmentWorkflows {
    private LiquiditySegmentWorkflows() {}

    public static LiquiditySegmentCoordinator newLiquiditySegmentCoordinator(LiquiditySegmentStore store, Clock clock, Registry flags) {
        return new LiquiditySegmentCoordinator(
                store,
                LiquiditySegmentRules.defaultLiquiditySegmentValidator(),
                clock,
                new ArrayList<>(),
                LiquiditySegmentEngines.defaultLiquiditySegmentEngine(flags));
    }
}
