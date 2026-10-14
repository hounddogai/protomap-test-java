package com.acme.finance.cashmgmt.liquidity.request;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class LiquidityMetricEngines {
    private LiquidityMetricEngines() {}

    public static LiquidityMetricEngine defaultLiquidityMetricEngine(Registry flags) {
        return new LiquidityMetricEngine(
                new ArrayList<>(List.of(
                        new RoundingLiquidityMetricAdjuster(0.5),
                        new FlaggedLiquidityMetricAdjuster(flags, "liquidity-metric-regional", 1.9),
                        new TieredLiquidityMetricAdjuster(
                                new ArrayList<>(List.of(2025.0, 6622.0)),
                                new ArrayList<>(List.of(1.1, 0.84))))),
                new ArrayList<>(),
                3.4,
                26723.9);
    }
}
