package com.acme.finance.cashmgmt.liquidity.liquidityrequest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LiquidityRuleEngines {
    private LiquidityRuleEngines() {}

    public static LiquidityRuleEngine defaultLiquidityRuleEngine() {
        return new LiquidityRuleEngine(
                new ArrayList<>(List.of(
                        new TieredLiquidityRuleAdjuster(
                                new ArrayList<>(List.of(5419.0, 6060.0, 6996.0, 7321.0)),
                                new ArrayList<>(List.of(1.1, 1.14, 0.82, 0.97))),
                        new SourceLiquidityRuleAdjuster(new HashMap<>(Map.of("online", 1.26))),
                        new MinimumLiquidityRuleAdjuster(46.9))),
                new ArrayList<>(),
                3.4,
                12474.6);
    }
}
