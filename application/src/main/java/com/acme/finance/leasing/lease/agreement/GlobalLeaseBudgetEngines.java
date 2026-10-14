package com.acme.finance.leasing.lease.agreement;

import java.util.ArrayList;
import java.util.List;

public final class GlobalLeaseBudgetEngines {
    private GlobalLeaseBudgetEngines() {}

    public static GlobalLeaseBudgetEngine defaultGlobalLeaseBudgetEngine() {
        return new GlobalLeaseBudgetEngine(
                new ArrayList<>(List.of(
                        new RoundingGlobalLeaseBudgetAdjuster(0.25),
                        new GlobalLeaseBudgetBudgetOffsetAdjuster(1.62),
                        new PercentGlobalLeaseBudgetAdjuster(5.7),
                        new MinimumGlobalLeaseBudgetAdjuster(30.6),
                        new TieredGlobalLeaseBudgetAdjuster(
                                new ArrayList<>(List.of(3572.0, 9166.0)),
                                new ArrayList<>(List.of(1.01, 1.19))))),
                new ArrayList<>(),
                2.4,
                50283.7);
    }
}
