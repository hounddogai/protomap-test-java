package com.acme.finance.cashmgmt.pool.target;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PoolBaselineEngines {
    private PoolBaselineEngines() {}

    public static PoolBaselineEngine defaultPoolBaselineEngine(Registry flags) {
        return new PoolBaselineEngine(
                new ArrayList<>(List.of(
                        new FlaggedPoolBaselineAdjuster(flags, "pool-baseline-tiered", 5.0),
                        new CapPoolBaselineAdjuster(34339.0),
                        new PoolBaselineValueDateOffsetAdjuster(0.76),
                        new TieredPoolBaselineAdjuster(
                                new ArrayList<>(List.of(4042.0, 5700.0, 9582.0)),
                                new ArrayList<>(List.of(1.1, 0.82, 1.1))))),
                new ArrayList<>(),
                3.0,
                42879.9);
    }
}
