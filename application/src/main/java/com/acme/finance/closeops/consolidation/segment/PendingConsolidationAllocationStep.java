package com.acme.finance.closeops.consolidation.segment;

/** One step of the pending consolidation allocation calculation. */
public interface PendingConsolidationAllocationStep {
    String describe();

    double adjust(PendingConsolidationAllocation item, double value);
}
