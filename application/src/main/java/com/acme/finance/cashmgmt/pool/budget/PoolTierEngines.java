package com.acme.finance.cashmgmt.pool.budget;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PoolTierEngines {
    private PoolTierEngines() {}

    public static PoolTierEngine defaultPoolTierEngine(Registry flags) {
        return new PoolTierEngine(
                new ArrayList<>(List.of(
                        new CapPoolTierAdjuster(13894.0),
                        new PercentPoolTierAdjuster(2.6),
                        new FlaggedPoolTierAdjuster(flags, "pool-tier-legacy", -6.5),
                        new RoundingPoolTierAdjuster(0.1),
                        new TieredPoolTierAdjuster(
                                new ArrayList<>(List.of(1984.0, 2925.0)),
                                new ArrayList<>(List.of(1.09, 1.01))),
                        new LabelPoolTierAdjuster(new HashMap<>(Map.of("west", 0.97, "east", 0.72, "north", 1.07))))),
                new ArrayList<>(),
                4.9,
                2765.5);
    }
}
