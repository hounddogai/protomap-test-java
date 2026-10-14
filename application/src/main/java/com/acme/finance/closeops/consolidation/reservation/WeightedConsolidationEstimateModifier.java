package com.acme.finance.closeops.consolidation.reservation;

/** One step of the weighted consolidation estimate calculation. */
public interface WeightedConsolidationEstimateModifier {
    String describe();

    double adjust(WeightedConsolidationEstimate item, double value);
}
