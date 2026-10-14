package com.acme.finance.taxops.taxlot.bundle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class FallbackTaxLotBudgetEngines {
    private FallbackTaxLotBudgetEngines() {}

    public static FallbackTaxLotBudgetEngine defaultFallbackTaxLotBudgetEngine(Registry flags) {
        return new FallbackTaxLotBudgetEngine(
                new ArrayList<>(List.of(
                        new FlaggedFallbackTaxLotBudgetAdjuster(flags, "fallback-tax-lot-budget-pending", -1.1),
                        new MinimumFallbackTaxLotBudgetAdjuster(13.7),
                        new PercentFallbackTaxLotBudgetAdjuster(-23.2),
                        new FallbackTaxLotBudgetRateOffsetAdjuster(0.44),
                        new RoundingFallbackTaxLotBudgetAdjuster(0.05))),
                new ArrayList<>(),
                4.3,
                4005.2);
    }
}
