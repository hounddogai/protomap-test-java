package com.acme.finance.credit.covenant.preference;

/** One step of the manual covenant tier calculation. */
public interface ManualCovenantTierAdjuster {
    String describe();

    double adjust(ManualCovenantTier item, double value);
}
