package com.acme.finance.closeops.consolidation.consolidationtarget;

import java.util.List;

/** A rule a consolidation budget must pass. Check returns its problems, or none. */
public interface ConsolidationBudgetRule {
    List<String> check(ConsolidationBudget item);
}
