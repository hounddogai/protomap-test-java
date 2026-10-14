package com.acme.finance.cashmgmt.liquidity.variance;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class CappedLiquidityVarianceWorkflows {
    private CappedLiquidityVarianceWorkflows() {}

    public static CappedLiquidityVarianceManager newCappedLiquidityVarianceManager(CappedLiquidityVarianceStore store, Clock clock, Registry flags) {
        return new CappedLiquidityVarianceManager(
                store,
                CappedLiquidityVarianceRules.defaultCappedLiquidityVarianceValidator(),
                clock,
                new ArrayList<>(),
                CappedLiquidityVarianceEngines.defaultCappedLiquidityVarianceEngine(flags));
    }
}
