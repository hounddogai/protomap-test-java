package com.acme.finance.fpna.driver.metric;

import java.util.List;

/** A rule a driver estimate must pass. Check returns its problems, or none. */
public interface DriverEstimateRule {
    List<String> check(DriverEstimate item);
}
