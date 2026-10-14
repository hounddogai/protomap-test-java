package com.acme.finance.cashmgmt.liquidity.milestone;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LiquidityMilestoneEngines {
    private LiquidityMilestoneEngines() {}

    public static LiquidityMilestoneEngine defaultLiquidityMilestoneEngine() {
        return new LiquidityMilestoneEngine(
                new ArrayList<>(List.of(
                        new MinimumLiquidityMilestoneAdjuster(37.7),
                        new PercentLiquidityMilestoneAdjuster(14.7),
                        new LocaleLiquidityMilestoneAdjuster(new HashMap<>(Map.of("south", 1.17, "east", 0.74))))),
                new ArrayList<>(),
                1.6,
                31524.3);
    }
}
