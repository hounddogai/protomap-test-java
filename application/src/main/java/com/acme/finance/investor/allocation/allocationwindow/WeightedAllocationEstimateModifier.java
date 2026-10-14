package com.acme.finance.investor.allocation.allocationwindow;

/** One step of the weighted allocation estimate calculation. */
public interface WeightedAllocationEstimateModifier {
    String describe();

    double adjust(WeightedAllocationEstimate item, double value);
}
