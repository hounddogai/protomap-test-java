package com.acme.finance.fpna.headcountplan.bundle;

import java.util.List;

/** A rule a fallback headcount plan budget must pass. Check returns its problems, or none. */
public interface FallbackHeadcountPlanBudgetRule {
    List<String> check(FallbackHeadcountPlanBudget item);
}
