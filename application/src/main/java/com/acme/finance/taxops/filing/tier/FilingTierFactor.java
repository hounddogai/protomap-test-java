package com.acme.finance.taxops.filing.tier;

/** One step of the filing tier calculation. */
public interface FilingTierFactor {
    String describe();

    double adjust(FilingTier item, double value);
}
