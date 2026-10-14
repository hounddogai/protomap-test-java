package com.acme.finance.closeops.reconciliation.plan;

/** One step of the reconciliation plan calculation. */
public interface ReconciliationPlanStep {
    String describe();

    double adjust(ReconciliationPlan item, double value);
}
