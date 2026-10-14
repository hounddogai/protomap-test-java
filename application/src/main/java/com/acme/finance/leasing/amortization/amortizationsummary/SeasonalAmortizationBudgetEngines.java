package com.acme.finance.leasing.amortization.amortizationsummary;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalAmortizationBudgetEngines {
    private SeasonalAmortizationBudgetEngines() {}

    public static SeasonalAmortizationBudgetEngine defaultSeasonalAmortizationBudgetEngine() {
        return new SeasonalAmortizationBudgetEngine(
                new ArrayList<>(List.of(
                        new TieredSeasonalAmortizationBudgetAdjuster(
                                new ArrayList<>(List.of(641.0, 3893.0, 4383.0, 4614.0)),
                                new ArrayList<>(List.of(1.14, 0.84, 0.98, 1.2))),
                        new RoundingSeasonalAmortizationBudgetAdjuster(0.25),
                        new PercentSeasonalAmortizationBudgetAdjuster(-22.6),
                        new MinimumSeasonalAmortizationBudgetAdjuster(34.1))),
                new ArrayList<>(),
                0.5,
                30152.5);
    }
}
