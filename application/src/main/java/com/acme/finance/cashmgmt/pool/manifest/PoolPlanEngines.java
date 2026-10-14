package com.acme.finance.cashmgmt.pool.manifest;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PoolPlanEngines {
    private PoolPlanEngines() {}

    public static PoolPlanEngine defaultPoolPlanEngine(Registry flags) {
        return new PoolPlanEngine(
                new ArrayList<>(List.of(
                        new CapPoolPlanAdjuster(25098.0),
                        new TieredPoolPlanAdjuster(
                                new ArrayList<>(List.of(2688.0, 2702.0, 6780.0, 9668.0)),
                                new ArrayList<>(List.of(1.09, 1.03, 0.93, 0.91))),
                        new PercentPoolPlanAdjuster(-18.2),
                        new FlaggedPoolPlanAdjuster(flags, "pool-plan-regional", -1.6))),
                new ArrayList<>(),
                4.8,
                19086.1);
    }
}
