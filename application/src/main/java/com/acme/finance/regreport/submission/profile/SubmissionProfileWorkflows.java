package com.acme.finance.regreport.submission.profile;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class SubmissionProfileWorkflows {
    private SubmissionProfileWorkflows() {}

    public static SubmissionProfileCoordinator newSubmissionProfileCoordinator(SubmissionProfileStore store, Clock clock) {
        return new SubmissionProfileCoordinator(
                store,
                SubmissionProfileRules.defaultSubmissionProfileValidator(),
                clock,
                new ArrayList<>(),
                SubmissionProfileEngines.defaultSubmissionProfileEngine());
    }
}
