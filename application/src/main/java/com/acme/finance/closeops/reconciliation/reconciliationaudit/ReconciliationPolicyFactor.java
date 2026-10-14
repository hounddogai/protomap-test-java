package com.acme.finance.closeops.reconciliation.reconciliationaudit;

/** One step of the reconciliation policy calculation. */
public interface ReconciliationPolicyFactor {
    String describe();

    double adjust(ReconciliationPolicy item, double value);
}
