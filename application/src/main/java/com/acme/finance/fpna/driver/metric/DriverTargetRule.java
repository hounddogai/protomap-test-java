package com.acme.finance.fpna.driver.metric;

import java.util.List;

/** A rule a driver target must pass. Check returns its problems, or none. */
public interface DriverTargetRule {
    List<String> check(DriverTarget item);
}
