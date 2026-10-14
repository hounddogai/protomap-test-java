package com.acme.finance.cashmgmt.pool.target;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PoolTargetEngines {
    private PoolTargetEngines() {}

    public static PoolTargetEngine defaultPoolTargetEngine(Registry flags) {
        return new PoolTargetEngine(
                new ArrayList<>(List.of(
                        new PoolTargetThresholdOffsetAdjuster(1.56),
                        new CapPoolTargetAdjuster(13232.0),
                        new TieredPoolTargetAdjuster(
                                new ArrayList<>(List.of(4252.0, 4446.0, 7803.0)),
                                new ArrayList<>(List.of(0.95, 0.87, 1.14))),
                        new FlaggedPoolTargetAdjuster(flags, "pool-target-rolling", -3.4),
                        new RoundingPoolTargetAdjuster(0.1),
                        new LabelPoolTargetAdjuster(new HashMap<>(Map.of("north", 1.03))))),
                new ArrayList<>(),
                4.7,
                40004.6);
    }
}
