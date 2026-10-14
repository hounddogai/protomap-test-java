package com.acme.finance.regreport.submission.submissionmetric;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class SubmissionBaselineWorkflows {
    private SubmissionBaselineWorkflows() {}

    public static SubmissionBaselineWorkflow newSubmissionBaselineWorkflow(SubmissionBaselineStore store, Clock clock, Registry flags) {
        return new SubmissionBaselineWorkflow(
                store,
                SubmissionBaselineRules.defaultSubmissionBaselineValidator(),
                clock,
                new ArrayList<>(),
                SubmissionBaselineEngines.defaultSubmissionBaselineEngine(flags));
    }
}
