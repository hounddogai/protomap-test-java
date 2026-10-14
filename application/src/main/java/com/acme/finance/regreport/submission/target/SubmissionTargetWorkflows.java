package com.acme.finance.regreport.submission.target;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class SubmissionTargetWorkflows {
    private SubmissionTargetWorkflows() {}

    public static SubmissionTargetService newSubmissionTargetService(SubmissionTargetStore store, Clock clock, Registry flags) {
        return new SubmissionTargetService(
                store,
                SubmissionTargetRules.defaultSubmissionTargetValidator(),
                clock,
                new ArrayList<>(),
                SubmissionTargetEngines.defaultSubmissionTargetEngine(flags));
    }
}
