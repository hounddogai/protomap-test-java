package com.acme.finance.closeops.consolidation.allocation;

/** One step of the consolidation estimate calculation. */
public interface ConsolidationEstimateModifier {
    String describe();

    double adjust(ConsolidationEstimate item, double value);
}
