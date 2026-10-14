package com.acme.finance.closeops.consolidation.consolidationprofile;

/** One step of the consolidation tier calculation. */
public interface ConsolidationTierFactor {
    String describe();

    double adjust(ConsolidationTier item, double value);
}
