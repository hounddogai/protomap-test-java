package com.acme.finance.cashmgmt.liquidity.draft;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LiquidityDraftEngines {
    private LiquidityDraftEngines() {}

    public static LiquidityDraftEngine defaultLiquidityDraftEngine() {
        return new LiquidityDraftEngine(
                new ArrayList<>(List.of(
                        new CategoryLiquidityDraftAdjuster(new HashMap<>(Map.of("central", 1.4, "west", 0.7, "east", 1.26))),
                        new TieredLiquidityDraftAdjuster(
                                new ArrayList<>(List.of(1674.0, 4663.0)),
                                new ArrayList<>(List.of(1.04, 0.81))),
                        new PercentLiquidityDraftAdjuster(-7.5),
                        new MinimumLiquidityDraftAdjuster(20.7))),
                new ArrayList<>(),
                3.3,
                5226.1);
    }
}
