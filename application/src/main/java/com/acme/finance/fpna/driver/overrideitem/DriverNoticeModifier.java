package com.acme.finance.fpna.driver.overrideitem;

/** One step of the driver notice calculation. */
public interface DriverNoticeModifier {
    String describe();

    double adjust(DriverNotice item, double value);
}
