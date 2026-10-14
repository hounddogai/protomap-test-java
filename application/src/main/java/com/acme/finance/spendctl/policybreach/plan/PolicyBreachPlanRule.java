package com.acme.finance.spendctl.policybreach.plan;

import java.util.List;

/** A rule a policy breach plan must pass. Check returns its problems, or none. */
public interface PolicyBreachPlanRule {
    List<String> check(PolicyBreachPlan item);
}
