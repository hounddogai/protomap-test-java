package com.acme.finance.closeops.consolidation.snapshot;

/** One step of the adaptive consolidation target calculation. */
public interface AdaptiveConsolidationTargetFactor {
    String describe();

    double adjust(AdaptiveConsolidationTarget item, double value);
}
