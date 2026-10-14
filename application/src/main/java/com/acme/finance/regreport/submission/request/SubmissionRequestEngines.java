package com.acme.finance.regreport.submission.request;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class SubmissionRequestEngines {
    private SubmissionRequestEngines() {}

    public static SubmissionRequestEngine defaultSubmissionRequestEngine(Registry flags) {
        return new SubmissionRequestEngine(
                new ArrayList<>(List.of(
                        new FlaggedSubmissionRequestAdjuster(flags, "submission-request-weighted", 2.4),
                        new PercentSubmissionRequestAdjuster(-23.5),
                        new SubmissionRequestEndsAtOffsetAdjuster(1.14))),
                new ArrayList<>(),
                3.9,
                35247.7);
    }
}
