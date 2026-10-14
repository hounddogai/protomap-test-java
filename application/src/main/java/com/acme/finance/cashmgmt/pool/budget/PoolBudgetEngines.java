package com.acme.finance.cashmgmt.pool.budget;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PoolBudgetEngines {
    private PoolBudgetEngines() {}

    public static PoolBudgetEngine defaultPoolBudgetEngine(Registry flags) {
        return new PoolBudgetEngine(
                new ArrayList<>(List.of(
                        new FlaggedPoolBudgetAdjuster(flags, "pool-budget-global", -5.5),
                        new MinimumPoolBudgetAdjuster(43.8),
                        new TieredPoolBudgetAdjuster(
                                new ArrayList<>(List.of(3213.0, 4583.0)),
                                new ArrayList<>(List.of(0.88, 0.88))),
                        new PercentPoolBudgetAdjuster(20.1),
                        new PoolBudgetWeightOffsetAdjuster(0.12),
                        new CapPoolBudgetAdjuster(41842.0))),
                new ArrayList<>(),
                3.2,
                38248.0);
    }
}
