package com.acme.finance.fpna.driver.overrideitem;

import java.util.List;

/** A rule a driver plan must pass. Check returns its problems, or none. */
public interface DriverPlanRule {
    List<String> check(DriverPlan item);
}
