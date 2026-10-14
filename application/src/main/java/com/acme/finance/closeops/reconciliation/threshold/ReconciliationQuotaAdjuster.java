package com.acme.finance.closeops.reconciliation.threshold;

/** One step of the reconciliation quota calculation. */
public interface ReconciliationQuotaAdjuster {
    String describe();

    double adjust(ReconciliationQuota item, double value);
}
