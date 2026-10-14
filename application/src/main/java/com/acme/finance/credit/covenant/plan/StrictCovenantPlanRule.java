package com.acme.finance.credit.covenant.plan;

import java.util.List;

/** A rule a strict covenant plan must pass. Check returns its problems, or none. */
public interface StrictCovenantPlanRule {
    List<String> check(StrictCovenantPlan item);
}
