package com.acme.finance.regreport.submission.submissionadjustment;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class SubmissionDraftWorkflows {
    private SubmissionDraftWorkflows() {}

    public static SubmissionDraftService newSubmissionDraftService(SubmissionDraftStore store, Clock clock) {
        return new SubmissionDraftService(
                store,
                SubmissionDraftRules.defaultSubmissionDraftValidator(),
                clock,
                new ArrayList<>());
    }
}
