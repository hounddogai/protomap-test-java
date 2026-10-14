package com.acme.finance.closeops.reconciliation.group;

/** One step of the rolling reconciliation segment calculation. */
public interface RollingReconciliationSegmentFactor {
    String describe();

    double adjust(RollingReconciliationSegment item, double value);
}
