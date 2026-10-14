package com.acme.finance.investor.distribution.snapshot;

import java.util.List;

/** A rule a tiered distribution budget must pass. Check returns its problems, or none. */
public interface TieredDistributionBudgetRule {
    List<String> check(TieredDistributionBudget item);
}
