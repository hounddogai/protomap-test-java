package com.acme.finance.taxops.filing.claim;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class FilingBudgetWorkflows {
    private FilingBudgetWorkflows() {}

    public static FilingBudgetManager newFilingBudgetManager(FilingBudgetStore store, Clock clock) {
        return new FilingBudgetManager(
                store,
                FilingBudgetRules.defaultFilingBudgetValidator(),
                clock,
                new ArrayList<>());
    }
}
