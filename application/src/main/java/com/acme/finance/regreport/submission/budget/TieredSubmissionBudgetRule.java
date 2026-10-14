package com.acme.finance.regreport.submission.budget;

import java.util.List;

/** A rule a tiered submission budget must pass. Check returns its problems, or none. */
public interface TieredSubmissionBudgetRule {
    List<String> check(TieredSubmissionBudget item);
}
