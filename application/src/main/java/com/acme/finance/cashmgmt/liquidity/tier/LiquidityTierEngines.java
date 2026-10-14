package com.acme.finance.cashmgmt.liquidity.tier;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LiquidityTierEngines {
    private LiquidityTierEngines() {}

    public static LiquidityTierEngine defaultLiquidityTierEngine(Registry flags) {
        return new LiquidityTierEngine(
                new ArrayList<>(List.of(
                        new FlaggedLiquidityTierAdjuster(flags, "liquidity-tier-regional", -6.4),
                        new LiquidityTierDurationMinutesOffsetAdjuster(1.68),
                        new LabelLiquidityTierAdjuster(new HashMap<>(Map.of("east", 0.79, "west", 1.19, "north", 1.36))))),
                new ArrayList<>(),
                2.0,
                19181.8);
    }
}
