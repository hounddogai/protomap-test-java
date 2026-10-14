package com.acme.finance.taxops.filing.filingmanifest;

/** One step of the weighted filing estimate calculation. */
public interface WeightedFilingEstimateModifier {
    String describe();

    double adjust(WeightedFilingEstimate item, double value);
}
