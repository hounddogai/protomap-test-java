package com.acme.finance.fpna.driver.proposal;

/** One step of the rolling driver tier calculation. */
public interface RollingDriverTierStep {
    String describe();

    double adjust(RollingDriverTier item, double value);
}
