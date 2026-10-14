package com.acme.finance.leasing.amortization.amortizationrule;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class LegacyAmortizationBudgetEngines {
    private LegacyAmortizationBudgetEngines() {}

    public static LegacyAmortizationBudgetEngine defaultLegacyAmortizationBudgetEngine(Registry flags) {
        return new LegacyAmortizationBudgetEngine(
                new ArrayList<>(List.of(
                        new FlaggedLegacyAmortizationBudgetAdjuster(flags, "legacy-amortization-budget-capped", -9.8),
                        new CapLegacyAmortizationBudgetAdjuster(41425.0),
                        new PercentLegacyAmortizationBudgetAdjuster(-15.7))),
                new ArrayList<>(),
                1.4,
                87259.7);
    }
}
