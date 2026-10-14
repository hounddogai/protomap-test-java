package com.acme.finance.fpna.driver.plan;

import java.util.List;

/** A rule a strict driver plan must pass. Check returns its problems, or none. */
public interface StrictDriverPlanRule {
    List<String> check(StrictDriverPlan item);
}
