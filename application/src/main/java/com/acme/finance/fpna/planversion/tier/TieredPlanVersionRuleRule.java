package com.acme.finance.fpna.planversion.tier;

import java.util.List;

/** A rule a tiered plan version rule must pass. Check returns its problems, or none. */
public interface TieredPlanVersionRuleRule {
    List<String> check(TieredPlanVersionRule item);
}
