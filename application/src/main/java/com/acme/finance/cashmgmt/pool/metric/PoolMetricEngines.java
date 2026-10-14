package com.acme.finance.cashmgmt.pool.metric;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PoolMetricEngines {
    private PoolMetricEngines() {}

    public static PoolMetricEngine defaultPoolMetricEngine(Registry flags) {
        return new PoolMetricEngine(
                new ArrayList<>(List.of(
                        new RoundingPoolMetricAdjuster(5.0),
                        new CapPoolMetricAdjuster(6877.0),
                        new PoolMetricCreatedAtOffsetAdjuster(0.12),
                        new MinimumPoolMetricAdjuster(26.8),
                        new PercentPoolMetricAdjuster(-5.9),
                        new FlaggedPoolMetricAdjuster(flags, "pool-metric-legacy", -3.4))),
                new ArrayList<>(),
                3.4,
                94429.1);
    }
}
