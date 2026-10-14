package com.acme.finance.regreport.submission.draft;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AdaptiveSubmissionDraftWorkflows {
    private AdaptiveSubmissionDraftWorkflows() {}

    public static AdaptiveSubmissionDraftWorkflow newAdaptiveSubmissionDraftWorkflow(AdaptiveSubmissionDraftStore store, Clock clock) {
        return new AdaptiveSubmissionDraftWorkflow(
                store,
                AdaptiveSubmissionDraftRules.defaultAdaptiveSubmissionDraftValidator(),
                clock,
                new ArrayList<>());
    }
}
