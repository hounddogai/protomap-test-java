package com.acme.finance.cashmgmt.pool.mapping;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PoolExceptionEngines {
    private PoolExceptionEngines() {}

    public static PoolExceptionEngine defaultPoolExceptionEngine(Registry flags) {
        return new PoolExceptionEngine(
                new ArrayList<>(List.of(
                        new FlaggedPoolExceptionAdjuster(flags, "pool-exception-capped", 1.2),
                        new RoundingPoolExceptionAdjuster(0.5),
                        new PoolExceptionCostOffsetAdjuster(1.65))),
                new ArrayList<>(),
                2.1,
                49833.4);
    }
}
