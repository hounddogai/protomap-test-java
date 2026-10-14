package com.acme.finance.fpna.driver.summary;

/** One step of the global driver exception calculation. */
public interface GlobalDriverExceptionModifier {
    String describe();

    double adjust(GlobalDriverException item, double value);
}
