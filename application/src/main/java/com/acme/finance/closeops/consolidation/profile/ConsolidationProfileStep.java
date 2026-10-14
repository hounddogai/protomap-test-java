package com.acme.finance.closeops.consolidation.profile;

/** One step of the consolidation profile calculation. */
public interface ConsolidationProfileStep {
    String describe();

    double adjust(ConsolidationProfile item, double value);
}
