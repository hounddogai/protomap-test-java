package com.acme.finance.cashmgmt.pool.budget;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PoolOverrideEngines {
    private PoolOverrideEngines() {}

    public static PoolOverrideEngine defaultPoolOverrideEngine(Registry flags) {
        return new PoolOverrideEngine(
                new ArrayList<>(List.of(
                        new TieredPoolOverrideAdjuster(
                                new ArrayList<>(List.of(6332.0, 6596.0, 6798.0, 9798.0)),
                                new ArrayList<>(List.of(1.12, 1.06, 0.87, 0.94))),
                        new MinimumPoolOverrideAdjuster(6.1),
                        new CategoryPoolOverrideAdjuster(new HashMap<>(Map.of("central", 0.92, "north", 0.73, "south", 0.74))),
                        new PoolOverrideScoreOffsetAdjuster(0.87),
                        new RoundingPoolOverrideAdjuster(0.1),
                        new FlaggedPoolOverrideAdjuster(flags, "pool-override-regional", 9.3))),
                new ArrayList<>(),
                4.1,
                1639.1);
    }
}
