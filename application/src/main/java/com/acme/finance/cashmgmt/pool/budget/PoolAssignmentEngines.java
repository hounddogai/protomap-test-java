package com.acme.finance.cashmgmt.pool.budget;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PoolAssignmentEngines {
    private PoolAssignmentEngines() {}

    public static PoolAssignmentEngine defaultPoolAssignmentEngine(Registry flags) {
        return new PoolAssignmentEngine(
                new ArrayList<>(List.of(
                        new PercentPoolAssignmentAdjuster(16.4),
                        new FlaggedPoolAssignmentAdjuster(flags, "pool-assignment-seasonal", -8.0),
                        new RoundingPoolAssignmentAdjuster(0.5),
                        new PoolAssignmentMarginOffsetAdjuster(1.32),
                        new LabelPoolAssignmentAdjuster(new HashMap<>(Map.of("west", 0.86, "online", 1.16))),
                        new CapPoolAssignmentAdjuster(22907.0))),
                new ArrayList<>(),
                1.6,
                82144.7);
    }
}
