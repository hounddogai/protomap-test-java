package com.acme.finance.leasing.renewal.renewaldraft;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RenewalBudgetEngines {
    private RenewalBudgetEngines() {}

    public static RenewalBudgetEngine defaultRenewalBudgetEngine(Registry flags) {
        return new RenewalBudgetEngine(
                new ArrayList<>(List.of(
                        new FlaggedRenewalBudgetAdjuster(flags, "renewal-budget-seasonal", -5.7),
                        new UnitRenewalBudgetAdjuster(new HashMap<>(Map.of("retail", 1.32))),
                        new TieredRenewalBudgetAdjuster(
                                new ArrayList<>(List.of(2067.0, 2616.0, 6475.0, 6593.0)),
                                new ArrayList<>(List.of(0.95, 1.0, 0.93, 1.09))))),
                new ArrayList<>(),
                4.6,
                66891.9);
    }
}
