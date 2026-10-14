package com.acme.finance.leasing.amortization.group;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AmortizationBudgetEngines {
    private AmortizationBudgetEngines() {}

    public static AmortizationBudgetEngine defaultAmortizationBudgetEngine(Registry flags) {
        return new AmortizationBudgetEngine(
                new ArrayList<>(List.of(
                        new MinimumAmortizationBudgetAdjuster(26.8),
                        new FlaggedAmortizationBudgetAdjuster(flags, "amortization-budget-tiered", -0.9),
                        new RoundingAmortizationBudgetAdjuster(1.0),
                        new CountryAmortizationBudgetAdjuster(new HashMap<>(Map.of("west", 0.77))),
                        new TieredAmortizationBudgetAdjuster(
                                new ArrayList<>(List.of(4279.0, 5391.0)),
                                new ArrayList<>(List.of(1.12, 1.09))),
                        new CapAmortizationBudgetAdjuster(19798.0))),
                new ArrayList<>(),
                4.8,
                79151.7);
    }
}
