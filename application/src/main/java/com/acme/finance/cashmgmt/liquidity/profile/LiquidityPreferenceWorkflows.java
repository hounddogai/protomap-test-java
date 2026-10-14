package com.acme.finance.cashmgmt.liquidity.profile;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LiquidityPreferenceWorkflows {
    private LiquidityPreferenceWorkflows() {}

    public static LiquidityPreferenceWorkflow newLiquidityPreferenceWorkflow(LiquidityPreferenceStore store, Clock clock) {
        return new LiquidityPreferenceWorkflow(
                store,
                LiquidityPreferenceRules.defaultLiquidityPreferenceValidator(),
                clock,
                new ArrayList<>(),
                LiquidityPreferenceEngines.defaultLiquidityPreferenceEngine());
    }
}
