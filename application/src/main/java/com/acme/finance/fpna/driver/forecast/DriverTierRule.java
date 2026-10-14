package com.acme.finance.fpna.driver.forecast;

import java.util.List;

/** A rule a driver tier must pass. Check returns its problems, or none. */
public interface DriverTierRule {
    List<String> check(DriverTier item);
}
