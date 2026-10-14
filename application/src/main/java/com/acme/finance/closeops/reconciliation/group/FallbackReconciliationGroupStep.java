package com.acme.finance.closeops.reconciliation.group;

/** One step of the fallback reconciliation group calculation. */
public interface FallbackReconciliationGroupStep {
    String describe();

    double adjust(FallbackReconciliationGroup item, double value);
}
