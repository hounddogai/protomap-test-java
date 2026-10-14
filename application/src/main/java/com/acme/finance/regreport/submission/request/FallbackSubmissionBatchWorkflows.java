package com.acme.finance.regreport.submission.request;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class FallbackSubmissionBatchWorkflows {
    private FallbackSubmissionBatchWorkflows() {}

    public static FallbackSubmissionBatchService newFallbackSubmissionBatchService(FallbackSubmissionBatchStore store, Clock clock) {
        return new FallbackSubmissionBatchService(
                store,
                FallbackSubmissionBatchRules.defaultFallbackSubmissionBatchValidator(),
                clock,
                new ArrayList<>(),
                FallbackSubmissionBatchEngines.defaultFallbackSubmissionBatchEngine());
    }
}
