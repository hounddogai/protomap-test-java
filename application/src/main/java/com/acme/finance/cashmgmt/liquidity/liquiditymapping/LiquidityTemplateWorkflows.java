package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LiquidityTemplateWorkflows {
    private LiquidityTemplateWorkflows() {}

    public static LiquidityTemplateManager newLiquidityTemplateManager(LiquidityTemplateStore store, Clock clock) {
        return new LiquidityTemplateManager(
                store,
                LiquidityTemplateRules.defaultLiquidityTemplateValidator(),
                clock,
                new ArrayList<>(),
                LiquidityTemplateEngines.defaultLiquidityTemplateEngine());
    }
}
