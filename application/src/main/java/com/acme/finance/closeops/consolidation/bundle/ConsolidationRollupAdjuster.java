package com.acme.finance.closeops.consolidation.bundle;

/** One step of the consolidation rollup calculation. */
public interface ConsolidationRollupAdjuster {
    String describe();

    double adjust(ConsolidationRollup item, double value);
}
