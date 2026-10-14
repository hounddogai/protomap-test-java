package com.acme.finance.regreport.submission.submissionrequest;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class StrictSubmissionRequestEngines {
    private StrictSubmissionRequestEngines() {}

    public static StrictSubmissionRequestEngine defaultStrictSubmissionRequestEngine(Registry flags) {
        return new StrictSubmissionRequestEngine(
                new ArrayList<>(List.of(
                        new RoundingStrictSubmissionRequestAdjuster(1.0),
                        new FlaggedStrictSubmissionRequestAdjuster(flags, "strict-submission-request-primary", 8.4),
                        new CapStrictSubmissionRequestAdjuster(30691.0),
                        new PercentStrictSubmissionRequestAdjuster(-14.1))),
                new ArrayList<>(),
                2.3,
                18876.9);
    }
}
