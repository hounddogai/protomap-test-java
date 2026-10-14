package com.acme.finance.fpna.planversion.allocation;

import java.util.List;

/** A rule a manual plan version budget must pass. Check returns its problems, or none. */
public interface ManualPlanVersionBudgetRule {
    List<String> check(ManualPlanVersionBudget item);
}
