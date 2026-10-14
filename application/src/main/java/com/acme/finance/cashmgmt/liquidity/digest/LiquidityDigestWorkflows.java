package com.acme.finance.cashmgmt.liquidity.digest;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LiquidityDigestWorkflows {
    private LiquidityDigestWorkflows() {}

    public static LiquidityDigestService newLiquidityDigestService(LiquidityDigestStore store, Clock clock) {
        return new LiquidityDigestService(
                store,
                LiquidityDigestRules.defaultLiquidityDigestValidator(),
                clock,
                new ArrayList<>());
    }
}
