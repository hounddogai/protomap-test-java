package com.acme.finance.cashmgmt.liquidity.group;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LegacyLiquidityThresholdWorkflows {
    private LegacyLiquidityThresholdWorkflows() {}

    public static LegacyLiquidityThresholdService newLegacyLiquidityThresholdService(LegacyLiquidityThresholdStore store, Clock clock) {
        return new LegacyLiquidityThresholdService(
                store,
                LegacyLiquidityThresholdRules.defaultLegacyLiquidityThresholdValidator(),
                clock,
                new ArrayList<>());
    }
}
