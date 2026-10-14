package com.acme.finance.fpna.driver.tier;

/** One step of the primary driver override calculation. */
public interface PrimaryDriverOverrideAdjuster {
    String describe();

    double adjust(PrimaryDriverOverride item, double value);
}
