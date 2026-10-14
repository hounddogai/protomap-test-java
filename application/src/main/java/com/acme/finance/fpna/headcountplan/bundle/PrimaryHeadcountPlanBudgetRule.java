package com.acme.finance.fpna.headcountplan.bundle;

import java.util.List;

/** A rule a primary headcount plan budget must pass. Check returns its problems, or none. */
public interface PrimaryHeadcountPlanBudgetRule {
    List<String> check(PrimaryHeadcountPlanBudget item);
}
