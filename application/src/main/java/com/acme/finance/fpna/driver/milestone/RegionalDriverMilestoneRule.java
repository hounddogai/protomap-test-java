package com.acme.finance.fpna.driver.milestone;

import java.util.List;

/** A rule a regional driver milestone must pass. Check returns its problems, or none. */
public interface RegionalDriverMilestoneRule {
    List<String> check(RegionalDriverMilestone item);
}
