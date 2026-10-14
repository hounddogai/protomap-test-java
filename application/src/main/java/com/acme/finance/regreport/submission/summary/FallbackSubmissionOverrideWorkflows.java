package com.acme.finance.regreport.submission.summary;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class FallbackSubmissionOverrideWorkflows {
    private FallbackSubmissionOverrideWorkflows() {}

    public static FallbackSubmissionOverrideCoordinator newFallbackSubmissionOverrideCoordinator(FallbackSubmissionOverrideStore store, Clock clock, Registry flags) {
        return new FallbackSubmissionOverrideCoordinator(
                store,
                FallbackSubmissionOverrideRules.defaultFallbackSubmissionOverrideValidator(),
                clock,
                new ArrayList<>(),
                FallbackSubmissionOverrideEngines.defaultFallbackSubmissionOverrideEngine(flags));
    }
}
