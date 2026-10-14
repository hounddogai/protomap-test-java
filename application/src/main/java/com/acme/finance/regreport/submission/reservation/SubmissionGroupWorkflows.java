package com.acme.finance.regreport.submission.reservation;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class SubmissionGroupWorkflows {
    private SubmissionGroupWorkflows() {}

    public static SubmissionGroupWorkflow newSubmissionGroupWorkflow(SubmissionGroupStore store, Clock clock) {
        return new SubmissionGroupWorkflow(
                store,
                SubmissionGroupRules.defaultSubmissionGroupValidator(),
                clock,
                new ArrayList<>(),
                SubmissionGroupEngines.defaultSubmissionGroupEngine());
    }
}
