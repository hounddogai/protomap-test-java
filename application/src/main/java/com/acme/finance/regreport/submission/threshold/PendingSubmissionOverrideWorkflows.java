package com.acme.finance.regreport.submission.threshold;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PendingSubmissionOverrideWorkflows {
    private PendingSubmissionOverrideWorkflows() {}

    public static PendingSubmissionOverrideDesk newPendingSubmissionOverrideDesk(PendingSubmissionOverrideStore store, Clock clock) {
        return new PendingSubmissionOverrideDesk(
                store,
                PendingSubmissionOverrideRules.defaultPendingSubmissionOverrideValidator(),
                clock,
                new ArrayList<>());
    }
}
