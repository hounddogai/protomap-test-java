package com.acme.finance.fpna.driver.ledger;

/** One step of the default driver tier calculation. */
public interface DefaultDriverTierStep {
    String describe();

    double adjust(DefaultDriverTier item, double value);
}
