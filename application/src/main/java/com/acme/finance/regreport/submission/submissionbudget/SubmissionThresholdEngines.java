package com.acme.finance.regreport.submission.submissionbudget;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SubmissionThresholdEngines {
    private SubmissionThresholdEngines() {}

    public static SubmissionThresholdEngine defaultSubmissionThresholdEngine(Registry flags) {
        return new SubmissionThresholdEngine(
                new ArrayList<>(List.of(
                        new FlaggedSubmissionThresholdAdjuster(flags, "submission-threshold-capped", 5.4),
                        new LabelSubmissionThresholdAdjuster(new HashMap<>(Map.of("east", 1.19))),
                        new MinimumSubmissionThresholdAdjuster(36.4))),
                new ArrayList<>(),
                0.3,
                31713.3);
    }
}
