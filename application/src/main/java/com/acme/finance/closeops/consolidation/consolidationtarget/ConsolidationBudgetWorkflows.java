package com.acme.finance.closeops.consolidation.consolidationtarget;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ConsolidationBudgetWorkflows {
    private ConsolidationBudgetWorkflows() {}

    public static ConsolidationBudgetDesk newConsolidationBudgetDesk(ConsolidationBudgetStore store, Clock clock) {
        return new ConsolidationBudgetDesk(
                store,
                ConsolidationBudgetRules.defaultConsolidationBudgetValidator(),
                clock,
                new ArrayList<>());
    }
}
