package com.acme.finance.closeops.consolidation.consolidationtarget;

import java.util.HashMap;

public final class ConsolidationBudgets {
    private ConsolidationBudgets() {}

    /** Starts a consolidation budget in status proposed. */
    public static ConsolidationBudget newConsolidationBudget(String code, String name) {
        return new ConsolidationBudget(code, name, 0, "", "", new HashMap<>(), 0, ConsolidationBudgetStatus.PROPOSED);
    }
}
