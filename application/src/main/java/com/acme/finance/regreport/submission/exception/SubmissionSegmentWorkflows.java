package com.acme.finance.regreport.submission.exception;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class SubmissionSegmentWorkflows {
    private SubmissionSegmentWorkflows() {}

    public static SubmissionSegmentWorkflow newSubmissionSegmentWorkflow(SubmissionSegmentStore store, Clock clock) {
        return new SubmissionSegmentWorkflow(
                store,
                SubmissionSegmentRules.defaultSubmissionSegmentValidator(),
                clock,
                new ArrayList<>());
    }
}
