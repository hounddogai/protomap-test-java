package com.acme.finance.regreport.submission.cycle;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class GlobalSubmissionCycleWorkflows {
    private GlobalSubmissionCycleWorkflows() {}

    public static GlobalSubmissionCycleCoordinator newGlobalSubmissionCycleCoordinator(GlobalSubmissionCycleStore store, Clock clock) {
        return new GlobalSubmissionCycleCoordinator(
                store,
                GlobalSubmissionCycleRules.defaultGlobalSubmissionCycleValidator(),
                clock,
                new ArrayList<>(),
                GlobalSubmissionCycleEngines.defaultGlobalSubmissionCycleEngine());
    }
}
