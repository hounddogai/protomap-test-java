package com.acme.finance.revrec.billing.metric;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RegionalBillingBudgetEngines {
    private RegionalBillingBudgetEngines() {}

    public static RegionalBillingBudgetEngine defaultRegionalBillingBudgetEngine(Registry flags) {
        return new RegionalBillingBudgetEngine(
                new ArrayList<>(List.of(
                        new CapRegionalBillingBudgetAdjuster(35694.0),
                        new UnitRegionalBillingBudgetAdjuster(
                                new HashMap<>(Map.of("south", 1.37, "east", 0.83, "retail", 1.02))),
                        new RoundingRegionalBillingBudgetAdjuster(0.25),
                        new FlaggedRegionalBillingBudgetAdjuster(flags, "regional-billing-budget-rolling", -3.2))),
                new ArrayList<>(),
                2.2,
                60244.7);
    }
}
