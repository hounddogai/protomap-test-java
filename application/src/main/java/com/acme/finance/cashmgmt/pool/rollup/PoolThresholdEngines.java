package com.acme.finance.cashmgmt.pool.rollup;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PoolThresholdEngines {
    private PoolThresholdEngines() {}

    public static PoolThresholdEngine defaultPoolThresholdEngine(Registry flags) {
        return new PoolThresholdEngine(
                new ArrayList<>(List.of(
                        new PoolThresholdCeilingOffsetAdjuster(1.68),
                        new TieredPoolThresholdAdjuster(
                                new ArrayList<>(List.of(832.0, 9786.0)),
                                new ArrayList<>(List.of(0.9, 0.89))),
                        new FlaggedPoolThresholdAdjuster(flags, "pool-threshold-strict", 5.6),
                        new CapPoolThresholdAdjuster(14407.0),
                        new MinimumPoolThresholdAdjuster(45.5))),
                new ArrayList<>(),
                4.8,
                22575.6);
    }
}
