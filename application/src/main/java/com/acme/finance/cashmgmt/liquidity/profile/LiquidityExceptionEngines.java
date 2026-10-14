package com.acme.finance.cashmgmt.liquidity.profile;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LiquidityExceptionEngines {
    private LiquidityExceptionEngines() {}

    public static LiquidityExceptionEngine defaultLiquidityExceptionEngine() {
        return new LiquidityExceptionEngine(
                new ArrayList<>(List.of(
                        new LiquidityExceptionCeilingOffsetAdjuster(0.6),
                        new UnitLiquidityExceptionAdjuster(new HashMap<>(Map.of("online", 1.35))),
                        new RoundingLiquidityExceptionAdjuster(0.25),
                        new CapLiquidityExceptionAdjuster(41844.0),
                        new PercentLiquidityExceptionAdjuster(20.4))),
                new ArrayList<>(),
                2.4,
                10625.1);
    }
}
