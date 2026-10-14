package com.acme.finance.closeops.consolidation.request;

/** One step of the lenient consolidation allocation calculation. */
public interface LenientConsolidationAllocationModifier {
    String describe();

    double adjust(LenientConsolidationAllocation item, double value);
}
