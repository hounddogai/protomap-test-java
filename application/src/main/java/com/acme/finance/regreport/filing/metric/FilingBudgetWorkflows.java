package com.acme.finance.regreport.filing.metric;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class FilingBudgetWorkflows {
    private FilingBudgetWorkflows() {}

    public static FilingBudgetService newFilingBudgetService(FilingBudgetStore store, Clock clock) {
        return new FilingBudgetService(
                store,
                FilingBudgetRules.defaultFilingBudgetValidator(),
                clock,
                new ArrayList<>(),
                FilingBudgetEngines.defaultFilingBudgetEngine());
    }
}
