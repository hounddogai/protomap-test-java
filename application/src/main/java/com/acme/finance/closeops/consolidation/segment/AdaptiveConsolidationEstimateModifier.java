package com.acme.finance.closeops.consolidation.segment;

/** One step of the adaptive consolidation estimate calculation. */
public interface AdaptiveConsolidationEstimateModifier {
    String describe();

    double adjust(AdaptiveConsolidationEstimate item, double value);
}
