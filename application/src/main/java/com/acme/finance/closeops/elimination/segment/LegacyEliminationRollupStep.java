package com.acme.finance.closeops.elimination.segment;

/** One step of the legacy elimination rollup calculation. */
public interface LegacyEliminationRollupStep {
    String describe();

    double adjust(LegacyEliminationRollup item, double value);
}
