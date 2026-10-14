package com.acme.finance.fpna.driver.cycle;

import java.util.List;

/** A rule a driver cycle must pass. Check returns its problems, or none. */
public interface DriverCycleRule {
    List<String> check(DriverCycle item);
}
