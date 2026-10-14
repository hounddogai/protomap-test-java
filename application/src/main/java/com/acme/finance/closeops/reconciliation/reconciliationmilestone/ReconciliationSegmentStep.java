package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

/** One step of the reconciliation segment calculation. */
public interface ReconciliationSegmentStep {
    String describe();

    double adjust(ReconciliationSegment item, double value);
}
