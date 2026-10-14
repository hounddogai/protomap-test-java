package com.acme.finance.regreport.filing.quota;

/** One step of the filing tier calculation. */
public interface FilingTierAdjuster {
    String describe();

    double adjust(FilingTier item, double value);
}
