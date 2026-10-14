package com.acme.finance.investor.nav.batch;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ManualNavBudgetEngines {
    private ManualNavBudgetEngines() {}

    public static ManualNavBudgetEngine defaultManualNavBudgetEngine(Registry flags) {
        return new ManualNavBudgetEngine(
                new ArrayList<>(List.of(
                        new MinimumManualNavBudgetAdjuster(39.9),
                        new RoundingManualNavBudgetAdjuster(0.1),
                        new FlaggedManualNavBudgetAdjuster(flags, "manual-nav-budget-weighted", 1.8),
                        new CapManualNavBudgetAdjuster(43841.0),
                        new ManualNavBudgetUpdatedAtOffsetAdjuster(1.16))),
                new ArrayList<>(),
                2.1,
                67933.2);
    }
}
