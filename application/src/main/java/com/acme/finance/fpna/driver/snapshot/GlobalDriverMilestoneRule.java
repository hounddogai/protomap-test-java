package com.acme.finance.fpna.driver.snapshot;

import java.util.List;

/** A rule a global driver milestone must pass. Check returns its problems, or none. */
public interface GlobalDriverMilestoneRule {
    List<String> check(GlobalDriverMilestone item);
}
