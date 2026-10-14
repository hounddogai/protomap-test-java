package com.acme.finance.fpna.driver.variance;

import java.util.List;

/** A rule a driver threshold must pass. Check returns its problems, or none. */
public interface DriverThresholdRule {
    List<String> check(DriverThreshold item);
}
