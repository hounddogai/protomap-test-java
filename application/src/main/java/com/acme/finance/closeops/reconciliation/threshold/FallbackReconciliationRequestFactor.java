package com.acme.finance.closeops.reconciliation.threshold;

/** One step of the fallback reconciliation request calculation. */
public interface FallbackReconciliationRequestFactor {
    String describe();

    double adjust(FallbackReconciliationRequest item, double value);
}
