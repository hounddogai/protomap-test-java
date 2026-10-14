package com.acme.finance.fpna.driver.driveroverride;

import java.util.List;

/** A rule a driver schedule must pass. Check returns its problems, or none. */
public interface DriverScheduleRule {
    List<String> check(DriverSchedule item);
}
