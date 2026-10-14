package com.acme.finance.regreport.submission.submissionbudget;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class SubmissionThresholdWorkflows {
    private SubmissionThresholdWorkflows() {}

    public static SubmissionThresholdCoordinator newSubmissionThresholdCoordinator(SubmissionThresholdStore store, Clock clock, Registry flags) {
        return new SubmissionThresholdCoordinator(
                store,
                SubmissionThresholdRules.defaultSubmissionThresholdValidator(),
                clock,
                new ArrayList<>(),
                SubmissionThresholdEngines.defaultSubmissionThresholdEngine(flags));
    }
}
