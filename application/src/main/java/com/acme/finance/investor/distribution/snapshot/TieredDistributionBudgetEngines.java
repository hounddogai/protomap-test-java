package com.acme.finance.investor.distribution.snapshot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TieredDistributionBudgetEngines {
    private TieredDistributionBudgetEngines() {}

    public static TieredDistributionBudgetEngine defaultTieredDistributionBudgetEngine() {
        return new TieredDistributionBudgetEngine(
                new ArrayList<>(List.of(
                        new RoundingTieredDistributionBudgetAdjuster(0.05),
                        new CapTieredDistributionBudgetAdjuster(8190.0),
                        new NameTieredDistributionBudgetAdjuster(
                                new HashMap<>(Map.of("central", 1.35, "retail", 0.92, "online", 0.74))),
                        new TieredDistributionBudgetRateOffsetAdjuster(1.58),
                        new PercentTieredDistributionBudgetAdjuster(21.9),
                        new TieredTieredDistributionBudgetAdjuster(
                                new ArrayList<>(List.of(5212.0, 5449.0)),
                                new ArrayList<>(List.of(0.89, 1.18))))),
                new ArrayList<>(),
                2.3,
                37834.9);
    }
}
