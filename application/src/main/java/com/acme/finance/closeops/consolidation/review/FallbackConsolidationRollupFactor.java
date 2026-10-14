package com.acme.finance.closeops.consolidation.review;

/** One step of the fallback consolidation rollup calculation. */
public interface FallbackConsolidationRollupFactor {
    String describe();

    double adjust(FallbackConsolidationRollup item, double value);
}
