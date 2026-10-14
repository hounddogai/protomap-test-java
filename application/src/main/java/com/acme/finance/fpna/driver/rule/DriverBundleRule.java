package com.acme.finance.fpna.driver.rule;

import java.util.List;

/** A rule a driver bundle must pass. Check returns its problems, or none. */
public interface DriverBundleRule {
    List<String> check(DriverBundle item);
}
