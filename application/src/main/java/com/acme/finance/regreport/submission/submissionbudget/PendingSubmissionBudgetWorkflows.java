package com.acme.finance.regreport.submission.submissionbudget;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PendingSubmissionBudgetWorkflows {
    private PendingSubmissionBudgetWorkflows() {}

    public static PendingSubmissionBudgetManager newPendingSubmissionBudgetManager(PendingSubmissionBudgetStore store, Clock clock) {
        return new PendingSubmissionBudgetManager(
                store,
                PendingSubmissionBudgetRules.defaultPendingSubmissionBudgetValidator(),
                clock,
                new ArrayList<>());
    }
}
