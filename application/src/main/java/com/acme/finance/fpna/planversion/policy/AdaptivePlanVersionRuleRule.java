package com.acme.finance.fpna.planversion.policy;

import java.util.List;

/** A rule a adaptive plan version rule must pass. Check returns its problems, or none. */
public interface AdaptivePlanVersionRuleRule {
    List<String> check(AdaptivePlanVersionRule item);
}
