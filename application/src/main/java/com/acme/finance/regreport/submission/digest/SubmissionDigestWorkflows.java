package com.acme.finance.regreport.submission.digest;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class SubmissionDigestWorkflows {
    private SubmissionDigestWorkflows() {}

    public static SubmissionDigestService newSubmissionDigestService(SubmissionDigestStore store, Clock clock) {
        return new SubmissionDigestService(
                store,
                SubmissionDigestRules.defaultSubmissionDigestValidator(),
                clock,
                new ArrayList<>());
    }
}
