package com.acme.finance.regreport.submission.adjustment;

import java.util.List;

/** A rule a submission budget must pass. Check returns its problems, or none. */
public interface SubmissionBudgetRule {
    List<String> check(SubmissionBudget item);
}
