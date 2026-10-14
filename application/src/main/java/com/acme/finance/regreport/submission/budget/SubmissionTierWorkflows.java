package com.acme.finance.regreport.submission.budget;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class SubmissionTierWorkflows {
    private SubmissionTierWorkflows() {}

    public static SubmissionTierManager newSubmissionTierManager(SubmissionTierStore store, Clock clock) {
        return new SubmissionTierManager(
                store,
                SubmissionTierRules.defaultSubmissionTierValidator(),
                clock,
                new ArrayList<>());
    }
}
