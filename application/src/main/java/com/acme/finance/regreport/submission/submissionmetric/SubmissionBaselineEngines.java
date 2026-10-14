package com.acme.finance.regreport.submission.submissionmetric;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SubmissionBaselineEngines {
    private SubmissionBaselineEngines() {}

    public static SubmissionBaselineEngine defaultSubmissionBaselineEngine(Registry flags) {
        return new SubmissionBaselineEngine(
                new ArrayList<>(List.of(
                        new SegmentSubmissionBaselineAdjuster(
                                new HashMap<>(Map.of("retail", 1.34, "south", 1.15, "central", 1.06))),
                        new FlaggedSubmissionBaselineAdjuster(flags, "submission-baseline-capped", 6.0),
                        new RoundingSubmissionBaselineAdjuster(0.5),
                        new SubmissionBaselineRetriesOffsetAdjuster(1.64),
                        new PercentSubmissionBaselineAdjuster(-22.4),
                        new CapSubmissionBaselineAdjuster(4475.0))),
                new ArrayList<>(),
                4.1,
                63787.6);
    }
}
