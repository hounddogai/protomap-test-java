package com.acme.finance.leasing.amortization.amortizationsummary;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class SeasonalAmortizationBudgetWorkflows {
    private SeasonalAmortizationBudgetWorkflows() {}

    public static SeasonalAmortizationBudgetCoordinator newSeasonalAmortizationBudgetCoordinator(SeasonalAmortizationBudgetStore store, Clock clock) {
        return new SeasonalAmortizationBudgetCoordinator(
                store,
                SeasonalAmortizationBudgetRules.defaultSeasonalAmortizationBudgetValidator(),
                clock,
                new ArrayList<>(),
                SeasonalAmortizationBudgetEngines.defaultSeasonalAmortizationBudgetEngine());
    }
}
