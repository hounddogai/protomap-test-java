package com.acme.finance.fpna.planversion.preference;

import java.util.List;

/** A rule a plan version budget must pass. Check returns its problems, or none. */
public interface PlanVersionBudgetRule {
    List<String> check(PlanVersionBudget item);
}
