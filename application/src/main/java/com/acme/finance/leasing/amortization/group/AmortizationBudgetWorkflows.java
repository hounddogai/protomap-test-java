package com.acme.finance.leasing.amortization.group;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class AmortizationBudgetWorkflows {
    private AmortizationBudgetWorkflows() {}

    public static AmortizationBudgetDesk newAmortizationBudgetDesk(AmortizationBudgetStore store, Clock clock, Registry flags) {
        return new AmortizationBudgetDesk(
                store,
                AmortizationBudgetRules.defaultAmortizationBudgetValidator(),
                clock,
                new ArrayList<>(),
                AmortizationBudgetEngines.defaultAmortizationBudgetEngine(flags));
    }
}
