package com.acme.finance.regreport.submission.target;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class SubmissionTargetEngines {
    private SubmissionTargetEngines() {}

    public static SubmissionTargetEngine defaultSubmissionTargetEngine(Registry flags) {
        return new SubmissionTargetEngine(
                new ArrayList<>(List.of(
                        new MinimumSubmissionTargetAdjuster(29.7),
                        new SubmissionTargetValueDateOffsetAdjuster(1.44),
                        new FlaggedSubmissionTargetAdjuster(flags, "submission-target-lenient", 6.2),
                        new PercentSubmissionTargetAdjuster(-1.9))),
                new ArrayList<>(),
                4.2,
                42605.9);
    }
}
