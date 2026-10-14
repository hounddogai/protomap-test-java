package com.acme.finance.closeops.consolidation.digest;

/** One step of the consolidation allocation calculation. */
public interface ConsolidationAllocationStep {
    String describe();

    double adjust(ConsolidationAllocation item, double value);
}
