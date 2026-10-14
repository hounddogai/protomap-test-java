package com.acme.finance.regreport.submission.submissionadjustment;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class SubmissionQuotaWorkflows {
    private SubmissionQuotaWorkflows() {}

    public static SubmissionQuotaWorkflow newSubmissionQuotaWorkflow(SubmissionQuotaStore store, Clock clock) {
        return new SubmissionQuotaWorkflow(
                store,
                SubmissionQuotaRules.defaultSubmissionQuotaValidator(),
                clock,
                new ArrayList<>());
    }
}
