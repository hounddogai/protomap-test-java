package com.acme.finance.closeops.reconciliation.budget;

/** One step of the reconciliation budget calculation. */
public interface ReconciliationBudgetFactor {
    String describe();

    double adjust(ReconciliationBudget item, double value);
}
