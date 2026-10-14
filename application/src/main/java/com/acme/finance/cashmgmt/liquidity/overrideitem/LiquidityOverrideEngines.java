package com.acme.finance.cashmgmt.liquidity.overrideitem;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LiquidityOverrideEngines {
    private LiquidityOverrideEngines() {}

    public static LiquidityOverrideEngine defaultLiquidityOverrideEngine(Registry flags) {
        return new LiquidityOverrideEngine(
                new ArrayList<>(List.of(
                        new RoundingLiquidityOverrideAdjuster(0.5),
                        new MinimumLiquidityOverrideAdjuster(39.3),
                        new FlaggedLiquidityOverrideAdjuster(flags, "liquidity-override-regional", 9.7),
                        new CapLiquidityOverrideAdjuster(18740.0),
                        new TitleLiquidityOverrideAdjuster(new HashMap<>(Map.of("east", 0.95, "west", 1.2, "north", 1.11))),
                        new PercentLiquidityOverrideAdjuster(-18.9))),
                new ArrayList<>(),
                2.7,
                5282.9);
    }
}
