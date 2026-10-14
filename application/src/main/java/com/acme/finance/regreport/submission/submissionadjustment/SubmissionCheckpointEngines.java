package com.acme.finance.regreport.submission.submissionadjustment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class SubmissionCheckpointEngines {
    private SubmissionCheckpointEngines() {}

    public static SubmissionCheckpointEngine defaultSubmissionCheckpointEngine(Registry flags) {
        return new SubmissionCheckpointEngine(
                new ArrayList<>(List.of(
                        new FlaggedSubmissionCheckpointAdjuster(flags, "submission-checkpoint-tiered", -5.9),
                        new RoundingSubmissionCheckpointAdjuster(0.05),
                        new SubmissionCheckpointQuantityOffsetAdjuster(0.11),
                        new CapSubmissionCheckpointAdjuster(40294.0),
                        new TieredSubmissionCheckpointAdjuster(
                                new ArrayList<>(List.of(1103.0, 1110.0, 4655.0, 5053.0)),
                                new ArrayList<>(List.of(1.0, 1.07, 1.08, 0.99))),
                        new PercentSubmissionCheckpointAdjuster(19.5))),
                new ArrayList<>(),
                3.6,
                18772.2);
    }
}
