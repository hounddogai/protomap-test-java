package com.acme.finance.cashmgmt.pool.threshold;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class TieredPoolBudgetEngines {
    private TieredPoolBudgetEngines() {}

    public static TieredPoolBudgetEngine defaultTieredPoolBudgetEngine(Registry flags) {
        return new TieredPoolBudgetEngine(
                new ArrayList<>(List.of(
                        new PercentTieredPoolBudgetAdjuster(-18.1),
                        new TieredTieredPoolBudgetAdjuster(
                                new ArrayList<>(List.of(805.0, 6456.0, 6722.0)),
                                new ArrayList<>(List.of(0.89, 1.17, 0.99))),
                        new RoundingTieredPoolBudgetAdjuster(0.25),
                        new FlaggedTieredPoolBudgetAdjuster(flags, "tiered-pool-budget-seasonal", -8.6))),
                new ArrayList<>(),
                3.5,
                38629.7);
    }
}
