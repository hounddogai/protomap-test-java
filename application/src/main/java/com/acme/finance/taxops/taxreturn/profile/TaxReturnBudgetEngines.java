package com.acme.finance.taxops.taxreturn.profile;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TaxReturnBudgetEngines {
    private TaxReturnBudgetEngines() {}

    public static TaxReturnBudgetEngine defaultTaxReturnBudgetEngine(Registry flags) {
        return new TaxReturnBudgetEngine(
                new ArrayList<>(List.of(
                        new RoundingTaxReturnBudgetAdjuster(0.25),
                        new TaxReturnBudgetWeightOffsetAdjuster(0.05),
                        new FlaggedTaxReturnBudgetAdjuster(flags, "tax-return-budget-fallback", 8.8),
                        new MinimumTaxReturnBudgetAdjuster(4.7),
                        new CategoryTaxReturnBudgetAdjuster(new HashMap<>(Map.of("central", 1.06, "south", 1.24))),
                        new TieredTaxReturnBudgetAdjuster(
                                new ArrayList<>(List.of(2939.0, 6828.0)),
                                new ArrayList<>(List.of(0.88, 1.19))))),
                new ArrayList<>(),
                3.3,
                92411.6);
    }
}
