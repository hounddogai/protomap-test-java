package com.acme.finance.regreport.filing.tier;

/** One step of the tiered filing tier calculation. */
public interface TieredFilingTierAdjuster {
    String describe();

    double adjust(TieredFilingTier item, double value);
}
