package com.acme.finance.closeops.reconciliation.budget;

import java.util.List;

/** A rule a reconciliation budget must pass. Check returns its problems, or none. */
public interface ReconciliationBudgetRule {
    List<String> check(ReconciliationBudget item);
}
