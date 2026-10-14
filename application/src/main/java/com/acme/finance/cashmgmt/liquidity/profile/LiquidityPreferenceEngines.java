package com.acme.finance.cashmgmt.liquidity.profile;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LiquidityPreferenceEngines {
    private LiquidityPreferenceEngines() {}

    public static LiquidityPreferenceEngine defaultLiquidityPreferenceEngine() {
        return new LiquidityPreferenceEngine(
                new ArrayList<>(List.of(
                        new PercentLiquidityPreferenceAdjuster(-4.5),
                        new NameLiquidityPreferenceAdjuster(new HashMap<>(Map.of("west", 0.93, "south", 1.23, "east", 0.8))),
                        new MinimumLiquidityPreferenceAdjuster(42.8),
                        new LiquidityPreferenceQuantityOffsetAdjuster(1.27))),
                new ArrayList<>(),
                3.2,
                52413.7);
    }
}
