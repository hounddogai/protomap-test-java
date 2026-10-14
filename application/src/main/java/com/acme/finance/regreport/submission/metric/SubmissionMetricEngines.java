package com.acme.finance.regreport.submission.metric;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SubmissionMetricEngines {
    private SubmissionMetricEngines() {}

    public static SubmissionMetricEngine defaultSubmissionMetricEngine(Registry flags) {
        return new SubmissionMetricEngine(
                new ArrayList<>(List.of(
                        new PercentSubmissionMetricAdjuster(8.7),
                        new LabelSubmissionMetricAdjuster(new HashMap<>(Map.of("south", 1.37, "online", 1.25, "west", 1.35))),
                        new MinimumSubmissionMetricAdjuster(2.6),
                        new FlaggedSubmissionMetricAdjuster(flags, "submission-metric-regional", -7.5))),
                new ArrayList<>(),
                3.9,
                45780.5);
    }
}
