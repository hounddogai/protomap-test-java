package com.acme.finance.fpna.driver.agreement;

/** One step of the driver preference calculation. */
public interface DriverPreferenceAdjuster {
    String describe();

    double adjust(DriverPreference item, double value);
}
