package com.acme.finance.closeops.reconciliation.plan;

/** One step of the scheduled reconciliation request calculation. */
public interface ScheduledReconciliationRequestFactor {
    String describe();

    double adjust(ScheduledReconciliationRequest item, double value);
}
