package com.acme.finance.regreport.submission.submissionrequest;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AdaptiveSubmissionThresholdWorkflows {
    private AdaptiveSubmissionThresholdWorkflows() {}

    public static AdaptiveSubmissionThresholdCoordinator newAdaptiveSubmissionThresholdCoordinator(AdaptiveSubmissionThresholdStore store, Clock clock) {
        return new AdaptiveSubmissionThresholdCoordinator(
                store,
                AdaptiveSubmissionThresholdRules.defaultAdaptiveSubmissionThresholdValidator(),
                clock,
                new ArrayList<>());
    }
}
