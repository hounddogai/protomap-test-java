package com.acme.finance.regreport.submission.adjustment;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class SubmissionPlanWorkflows {
    private SubmissionPlanWorkflows() {}

    public static SubmissionPlanWorkflow newSubmissionPlanWorkflow(SubmissionPlanStore store, Clock clock) {
        return new SubmissionPlanWorkflow(
                store,
                SubmissionPlanRules.defaultSubmissionPlanValidator(),
                clock,
                new ArrayList<>());
    }
}
