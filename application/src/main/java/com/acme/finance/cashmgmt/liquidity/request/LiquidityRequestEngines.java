package com.acme.finance.cashmgmt.liquidity.request;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LiquidityRequestEngines {
    private LiquidityRequestEngines() {}

    public static LiquidityRequestEngine defaultLiquidityRequestEngine() {
        return new LiquidityRequestEngine(
                new ArrayList<>(List.of(
                        new LiquidityRequestQuantityOffsetAdjuster(1.82),
                        new MinimumLiquidityRequestAdjuster(15.6),
                        new UnitLiquidityRequestAdjuster(new HashMap<>(Map.of("north", 1.22))),
                        new PercentLiquidityRequestAdjuster(-20.1),
                        new RoundingLiquidityRequestAdjuster(0.5),
                        new TieredLiquidityRequestAdjuster(
                                new ArrayList<>(List.of(2540.0, 7431.0)),
                                new ArrayList<>(List.of(0.84, 0.85))))),
                new ArrayList<>(),
                0.8,
                15987.7);
    }
}
