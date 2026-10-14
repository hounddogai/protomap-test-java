package com.acme.finance.credit.covenant.rollup;

import java.util.List;

/** A rule a covenant plan must pass. Check returns its problems, or none. */
public interface CovenantPlanRule {
    List<String> check(CovenantPlan item);
}
