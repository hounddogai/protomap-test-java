package com.acme.finance.closeops.consolidation.cycle;

/** One step of the consolidation mapping calculation. */
public interface ConsolidationMappingAdjuster {
    String describe();

    double adjust(ConsolidationMapping item, double value);
}
