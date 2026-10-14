package com.acme.finance.closeops.reconciliation.rule;

/** One step of the seasonal reconciliation override calculation. */
public interface SeasonalReconciliationOverrideAdjuster {
    String describe();

    double adjust(SeasonalReconciliationOverride item, double value);
}
