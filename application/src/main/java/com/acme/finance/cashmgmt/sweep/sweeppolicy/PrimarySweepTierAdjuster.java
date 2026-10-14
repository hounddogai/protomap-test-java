package com.acme.finance.cashmgmt.sweep.sweeppolicy;

/** One step of the primary sweep tier calculation. */
public interface PrimarySweepTierAdjuster {
    String describe();

    double adjust(PrimarySweepTier item, double value);
}
