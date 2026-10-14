package com.acme.finance.fpna.driver.proposal;

/** One step of the strict driver exception calculation. */
public interface StrictDriverExceptionFactor {
    String describe();

    double adjust(StrictDriverException item, double value);
}
