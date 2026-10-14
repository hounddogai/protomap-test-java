package com.acme.finance.cashmgmt.liquidity.variance;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class DefaultLiquidityAdjustmentWorkflows {
    private DefaultLiquidityAdjustmentWorkflows() {}

    public static DefaultLiquidityAdjustmentService newDefaultLiquidityAdjustmentService(DefaultLiquidityAdjustmentStore store, Clock clock, Registry flags) {
        return new DefaultLiquidityAdjustmentService(
                store,
                DefaultLiquidityAdjustmentRules.defaultDefaultLiquidityAdjustmentValidator(),
                clock,
                new ArrayList<>(),
                DefaultLiquidityAdjustmentEngines.defaultDefaultLiquidityAdjustmentEngine(flags));
    }
}
