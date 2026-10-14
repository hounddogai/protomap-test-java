package com.acme.finance.fpna.driver.snapshot;

/** One step of the rolling driver request calculation. */
public interface RollingDriverRequestStep {
    String describe();

    double adjust(RollingDriverRequest item, double value);
}
