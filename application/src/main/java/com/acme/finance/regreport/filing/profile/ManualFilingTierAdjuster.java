package com.acme.finance.regreport.filing.profile;

/** One step of the manual filing tier calculation. */
public interface ManualFilingTierAdjuster {
    String describe();

    double adjust(ManualFilingTier item, double value);
}
