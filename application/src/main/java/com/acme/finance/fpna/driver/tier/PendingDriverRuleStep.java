package com.acme.finance.fpna.driver.tier;

/** One step of the pending driver rule calculation. */
public interface PendingDriverRuleStep {
    String describe();

    double adjust(PendingDriverRule item, double value);
}
