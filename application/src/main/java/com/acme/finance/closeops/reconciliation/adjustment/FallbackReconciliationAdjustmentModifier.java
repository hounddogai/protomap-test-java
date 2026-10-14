package com.acme.finance.closeops.reconciliation.adjustment;

/** One step of the fallback reconciliation adjustment calculation. */
public interface FallbackReconciliationAdjustmentModifier {
    String describe();

    double adjust(FallbackReconciliationAdjustment item, double value);
}
