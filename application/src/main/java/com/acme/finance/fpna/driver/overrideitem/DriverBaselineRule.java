package com.acme.finance.fpna.driver.overrideitem;

import java.util.List;

/** A rule a driver baseline must pass. Check returns its problems, or none. */
public interface DriverBaselineRule {
    List<String> check(DriverBaseline item);
}
