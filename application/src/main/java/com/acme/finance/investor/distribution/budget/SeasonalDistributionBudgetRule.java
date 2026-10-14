package com.acme.finance.investor.distribution.budget;

import java.util.List;

/** A rule a seasonal distribution budget must pass. Check returns its problems, or none. */
public interface SeasonalDistributionBudgetRule {
    List<String> check(SeasonalDistributionBudget item);
}
