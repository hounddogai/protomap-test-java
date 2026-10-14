package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class GlobalLiquidityMappingWorkflows {
    private GlobalLiquidityMappingWorkflows() {}

    public static GlobalLiquidityMappingManager newGlobalLiquidityMappingManager(GlobalLiquidityMappingStore store, Clock clock) {
        return new GlobalLiquidityMappingManager(
                store,
                GlobalLiquidityMappingRules.defaultGlobalLiquidityMappingValidator(),
                clock,
                new ArrayList<>(),
                GlobalLiquidityMappingEngines.defaultGlobalLiquidityMappingEngine());
    }
}
