package com.acme.finance.fpna.planversion.preference;

import java.util.List;

/** A rule a plan version rule must pass. Check returns its problems, or none. */
public interface PlanVersionRuleRule {
    List<String> check(PlanVersionRule item);
}
