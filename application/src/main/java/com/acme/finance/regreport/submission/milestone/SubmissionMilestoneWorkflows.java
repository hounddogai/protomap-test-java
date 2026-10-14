package com.acme.finance.regreport.submission.milestone;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class SubmissionMilestoneWorkflows {
    private SubmissionMilestoneWorkflows() {}

    public static SubmissionMilestoneWorkflow newSubmissionMilestoneWorkflow(SubmissionMilestoneStore store, Clock clock) {
        return new SubmissionMilestoneWorkflow(
                store,
                SubmissionMilestoneRules.defaultSubmissionMilestoneValidator(),
                clock,
                new ArrayList<>(),
                SubmissionMilestoneEngines.defaultSubmissionMilestoneEngine());
    }
}
