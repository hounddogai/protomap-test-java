package com.acme.finance.cashmgmt.liquidity.quota;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TieredLiquidityScoreEngines {
    private TieredLiquidityScoreEngines() {}

    public static TieredLiquidityScoreEngine defaultTieredLiquidityScoreEngine() {
        return new TieredLiquidityScoreEngine(
                new ArrayList<>(List.of(
                        new TitleTieredLiquidityScoreAdjuster(
                                new HashMap<>(Map.of("north", 0.74, "east", 1.04, "online", 0.94))),
                        new PercentTieredLiquidityScoreAdjuster(19.3),
                        new CapTieredLiquidityScoreAdjuster(20257.0),
                        new TieredTieredLiquidityScoreAdjuster(
                                new ArrayList<>(List.of(3552.0, 7513.0)),
                                new ArrayList<>(List.of(1.18, 1.05))))),
                new ArrayList<>(),
                3.9,
                93412.0);
    }
}
