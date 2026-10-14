package com.acme.finance.cashmgmt.pool.rollup;

import java.util.ArrayList;
import java.util.List;

public final class PoolRollupEngines {
    private PoolRollupEngines() {}

    public static PoolRollupEngine defaultPoolRollupEngine() {
        return new PoolRollupEngine(
                new ArrayList<>(List.of(
                        new TieredPoolRollupAdjuster(
                                new ArrayList<>(List.of(6633.0, 8105.0)),
                                new ArrayList<>(List.of(0.86, 0.84))),
                        new RoundingPoolRollupAdjuster(0.5),
                        new PoolRollupStartsAtOffsetAdjuster(0.87),
                        new MinimumPoolRollupAdjuster(36.8))),
                new ArrayList<>(),
                0.1,
                90334.6);
    }
}
