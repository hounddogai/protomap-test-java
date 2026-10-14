package com.acme.finance.closeops.reconciliation.rule;

/** One step of the reconciliation rule calculation. */
public interface ReconciliationRuleFactor {
    String describe();

    double adjust(ReconciliationRule item, double value);
}
