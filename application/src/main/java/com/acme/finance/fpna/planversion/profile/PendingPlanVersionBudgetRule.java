package com.acme.finance.fpna.planversion.profile;

import java.util.List;

/** A rule a pending plan version budget must pass. Check returns its problems, or none. */
public interface PendingPlanVersionBudgetRule {
    List<String> check(PendingPlanVersionBudget item);
}
