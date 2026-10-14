package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

/** One step of the legacy reconciliation milestone calculation. */
public interface LegacyReconciliationMilestoneModifier {
    String describe();

    double adjust(LegacyReconciliationMilestone item, double value);
}
