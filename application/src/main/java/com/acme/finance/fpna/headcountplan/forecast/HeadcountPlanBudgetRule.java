package com.acme.finance.fpna.headcountplan.forecast;

import java.util.List;

/** A rule a headcount plan budget must pass. Check returns its problems, or none. */
public interface HeadcountPlanBudgetRule {
    List<String> check(HeadcountPlanBudget item);
}
