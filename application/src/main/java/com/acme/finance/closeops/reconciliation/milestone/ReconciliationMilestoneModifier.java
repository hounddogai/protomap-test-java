package com.acme.finance.closeops.reconciliation.milestone;

/** One step of the reconciliation milestone calculation. */
public interface ReconciliationMilestoneModifier {
    String describe();

    double adjust(ReconciliationMilestone item, double value);
}
