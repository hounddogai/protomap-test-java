package com.acme.finance.cashmgmt.pool.segment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PoolSegmentEngines {
    private PoolSegmentEngines() {}

    public static PoolSegmentEngine defaultPoolSegmentEngine(Registry flags) {
        return new PoolSegmentEngine(
                new ArrayList<>(List.of(
                        new TieredPoolSegmentAdjuster(
                                new ArrayList<>(List.of(1700.0, 2712.0, 2780.0)),
                                new ArrayList<>(List.of(1.0, 0.82, 1.06))),
                        new MinimumPoolSegmentAdjuster(7.6),
                        new NamePoolSegmentAdjuster(new HashMap<>(Map.of("online", 1.28, "north", 1.04, "west", 0.87))),
                        new CapPoolSegmentAdjuster(14217.0),
                        new FlaggedPoolSegmentAdjuster(flags, "pool-segment-global", 8.4))),
                new ArrayList<>(),
                0.3,
                54010.9);
    }
}
