package com.acme.finance.regreport.submission.budget;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class TieredSubmissionBudgetWorkflows {
    private TieredSubmissionBudgetWorkflows() {}

    public static TieredSubmissionBudgetDesk newTieredSubmissionBudgetDesk(TieredSubmissionBudgetStore store, Clock clock) {
        return new TieredSubmissionBudgetDesk(
                store,
                TieredSubmissionBudgetRules.defaultTieredSubmissionBudgetValidator(),
                clock,
                new ArrayList<>());
    }
}
