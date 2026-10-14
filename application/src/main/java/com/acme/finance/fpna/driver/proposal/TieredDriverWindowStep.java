package com.acme.finance.fpna.driver.proposal;

/** One step of the tiered driver window calculation. */
public interface TieredDriverWindowStep {
    String describe();

    double adjust(TieredDriverWindow item, double value);
}
