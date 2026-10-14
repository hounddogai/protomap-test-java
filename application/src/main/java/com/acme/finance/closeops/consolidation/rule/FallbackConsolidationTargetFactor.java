package com.acme.finance.closeops.consolidation.rule;

/** One step of the fallback consolidation target calculation. */
public interface FallbackConsolidationTargetFactor {
    String describe();

    double adjust(FallbackConsolidationTarget item, double value);
}
