package com.acme.finance.closeops.consolidation.metric;

/** One step of the strict consolidation profile calculation. */
public interface StrictConsolidationProfileFactor {
    String describe();

    double adjust(StrictConsolidationProfile item, double value);
}
