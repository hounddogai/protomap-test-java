package com.acme.finance.regreport.submission.submissionmetric;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PendingSubmissionMetricWorkflows {
    private PendingSubmissionMetricWorkflows() {}

    public static PendingSubmissionMetricWorkflow newPendingSubmissionMetricWorkflow(PendingSubmissionMetricStore store, Clock clock) {
        return new PendingSubmissionMetricWorkflow(
                store,
                PendingSubmissionMetricRules.defaultPendingSubmissionMetricValidator(),
                clock,
                new ArrayList<>());
    }
}
