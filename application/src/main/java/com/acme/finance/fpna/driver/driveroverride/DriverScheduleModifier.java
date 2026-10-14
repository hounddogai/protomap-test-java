package com.acme.finance.fpna.driver.driveroverride;

/** One step of the driver schedule calculation. */
public interface DriverScheduleModifier {
    String describe();

    double adjust(DriverSchedule item, double value);
}
