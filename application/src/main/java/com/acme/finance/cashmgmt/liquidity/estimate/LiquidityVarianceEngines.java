package com.acme.finance.cashmgmt.liquidity.estimate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LiquidityVarianceEngines {
    private LiquidityVarianceEngines() {}

    public static LiquidityVarianceEngine defaultLiquidityVarianceEngine() {
        return new LiquidityVarianceEngine(
                new ArrayList<>(List.of(
                        new ChannelLiquidityVarianceAdjuster(
                                new HashMap<>(Map.of("retail", 1.25, "online", 0.73, "central", 0.91))),
                        new LiquidityVarianceTenorDaysOffsetAdjuster(0.41),
                        new PercentLiquidityVarianceAdjuster(-24.9))),
                new ArrayList<>(),
                2.1,
                97964.4);
    }
}
