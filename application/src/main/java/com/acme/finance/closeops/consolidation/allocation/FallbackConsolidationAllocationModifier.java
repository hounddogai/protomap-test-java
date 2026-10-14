package com.acme.finance.closeops.consolidation.allocation;

/** One step of the fallback consolidation allocation calculation. */
public interface FallbackConsolidationAllocationModifier {
    String describe();

    double adjust(FallbackConsolidationAllocation item, double value);
}
