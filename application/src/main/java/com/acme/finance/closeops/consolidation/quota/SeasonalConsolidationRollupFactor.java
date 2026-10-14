package com.acme.finance.closeops.consolidation.quota;

/** One step of the seasonal consolidation rollup calculation. */
public interface SeasonalConsolidationRollupFactor {
    String describe();

    double adjust(SeasonalConsolidationRollup item, double value);
}
