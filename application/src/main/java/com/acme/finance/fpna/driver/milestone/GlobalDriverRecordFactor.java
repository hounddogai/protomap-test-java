package com.acme.finance.fpna.driver.milestone;

/** One step of the global driver record calculation. */
public interface GlobalDriverRecordFactor {
    String describe();

    double adjust(GlobalDriverRecord item, double value);
}
