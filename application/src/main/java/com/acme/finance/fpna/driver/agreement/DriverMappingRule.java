package com.acme.finance.fpna.driver.agreement;

import java.util.List;

/** A rule a driver mapping must pass. Check returns its problems, or none. */
public interface DriverMappingRule {
    List<String> check(DriverMapping item);
}
