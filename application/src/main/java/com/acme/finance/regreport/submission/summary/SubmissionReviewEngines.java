package com.acme.finance.regreport.submission.summary;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class SubmissionReviewEngines {
    private SubmissionReviewEngines() {}

    public static SubmissionReviewEngine defaultSubmissionReviewEngine(Registry flags) {
        return new SubmissionReviewEngine(
                new ArrayList<>(List.of(
                        new FlaggedSubmissionReviewAdjuster(flags, "submission-review-legacy", -7.1),
                        new TieredSubmissionReviewAdjuster(
                                new ArrayList<>(List.of(634.0, 5492.0, 5770.0, 9173.0)),
                                new ArrayList<>(List.of(1.01, 0.92, 0.95, 0.97))),
                        new MinimumSubmissionReviewAdjuster(38.1),
                        new PercentSubmissionReviewAdjuster(-18.7))),
                new ArrayList<>(),
                0.7,
                66761.8);
    }
}
