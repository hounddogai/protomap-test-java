package com.acme.finance.cashmgmt.pool.milestone;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PoolRuleEngines {
    private PoolRuleEngines() {}

    public static PoolRuleEngine defaultPoolRuleEngine() {
        return new PoolRuleEngine(
                new ArrayList<>(List.of(
                        new RoundingPoolRuleAdjuster(0.1),
                        new ChannelPoolRuleAdjuster(new HashMap<>(Map.of("south", 1.34))),
                        new PercentPoolRuleAdjuster(-11.0),
                        new TieredPoolRuleAdjuster(
                                new ArrayList<>(List.of(572.0, 2610.0, 7412.0, 9451.0)),
                                new ArrayList<>(List.of(1.01, 0.86, 1.13, 1.09))))),
                new ArrayList<>(),
                0.5,
                37620.8);
    }
}
