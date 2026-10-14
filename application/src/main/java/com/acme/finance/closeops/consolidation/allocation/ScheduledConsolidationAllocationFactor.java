package com.acme.finance.closeops.consolidation.allocation;

/** One step of the scheduled consolidation allocation calculation. */
public interface ScheduledConsolidationAllocationFactor {
    String describe();

    double adjust(ScheduledConsolidationAllocation item, double value);
}
