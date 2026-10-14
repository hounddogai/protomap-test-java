package com.acme.finance.leasing.amortization.amortizationrule;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class LegacyAmortizationBudgetWorkflows {
    private LegacyAmortizationBudgetWorkflows() {}

    public static LegacyAmortizationBudgetCoordinator newLegacyAmortizationBudgetCoordinator(LegacyAmortizationBudgetStore store, Clock clock, Registry flags) {
        return new LegacyAmortizationBudgetCoordinator(
                store,
                LegacyAmortizationBudgetRules.defaultLegacyAmortizationBudgetValidator(),
                clock,
                new ArrayList<>(),
                LegacyAmortizationBudgetEngines.defaultLegacyAmortizationBudgetEngine(flags));
    }
}
