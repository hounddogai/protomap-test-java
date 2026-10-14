package com.acme.finance.regreport.submission.submissionbudget;

import java.util.List;

/** A rule a pending submission budget must pass. Check returns its problems, or none. */
public interface PendingSubmissionBudgetRule {
    List<String> check(PendingSubmissionBudget item);
}
