package com.acme.finance.fpna.driver.metric;

/** One step of the adaptive driver baseline calculation. */
public interface AdaptiveDriverBaselineStep {
    String describe();

    double adjust(AdaptiveDriverBaseline item, double value);
}
