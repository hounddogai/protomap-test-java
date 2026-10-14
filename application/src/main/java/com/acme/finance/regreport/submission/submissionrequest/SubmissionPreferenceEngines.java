package com.acme.finance.regreport.submission.submissionrequest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SubmissionPreferenceEngines {
    private SubmissionPreferenceEngines() {}

    public static SubmissionPreferenceEngine defaultSubmissionPreferenceEngine() {
        return new SubmissionPreferenceEngine(
                new ArrayList<>(List.of(
                        new NameSubmissionPreferenceAdjuster(new HashMap<>(Map.of("south", 0.8, "central", 1.17))),
                        new PercentSubmissionPreferenceAdjuster(1.3),
                        new RoundingSubmissionPreferenceAdjuster(0.05),
                        new TieredSubmissionPreferenceAdjuster(
                                new ArrayList<>(List.of(2711.0, 5236.0)),
                                new ArrayList<>(List.of(1.12, 0.97))),
                        new SubmissionPreferenceScoreOffsetAdjuster(1.27))),
                new ArrayList<>(),
                0.4,
                15423.5);
    }
}
