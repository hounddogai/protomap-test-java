package com.acme.finance.fpna.driver.summary;

/** One step of the adaptive driver window calculation. */
public interface AdaptiveDriverWindowAdjuster {
    String describe();

    double adjust(AdaptiveDriverWindow item, double value);
}
