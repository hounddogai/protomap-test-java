package com.acme.finance.cashmgmt.pool.quota;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PoolBatchEngines {
    private PoolBatchEngines() {}

    public static PoolBatchEngine defaultPoolBatchEngine(Registry flags) {
        return new PoolBatchEngine(
                new ArrayList<>(List.of(
                        new PercentPoolBatchAdjuster(1.4),
                        new FlaggedPoolBatchAdjuster(flags, "pool-batch-manual", 2.8),
                        new PoolBatchRevisionOffsetAdjuster(1.93),
                        new MinimumPoolBatchAdjuster(11.6),
                        new LabelPoolBatchAdjuster(new HashMap<>(Map.of("central", 0.77, "east", 1.19, "west", 1.07))))),
                new ArrayList<>(),
                3.8,
                55012.2);
    }
}
