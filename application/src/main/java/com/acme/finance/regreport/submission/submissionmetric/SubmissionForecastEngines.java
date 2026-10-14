package com.acme.finance.regreport.submission.submissionmetric;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SubmissionForecastEngines {
    private SubmissionForecastEngines() {}

    public static SubmissionForecastEngine defaultSubmissionForecastEngine(Registry flags) {
        return new SubmissionForecastEngine(
                new ArrayList<>(List.of(
                        new LocaleSubmissionForecastAdjuster(new HashMap<>(Map.of("east", 1.09, "north", 0.82))),
                        new FlaggedSubmissionForecastAdjuster(flags, "submission-forecast-strict", 5.9),
                        new PercentSubmissionForecastAdjuster(-19.5),
                        new CapSubmissionForecastAdjuster(36915.0),
                        new MinimumSubmissionForecastAdjuster(33.6))),
                new ArrayList<>(),
                1.9,
                16699.0);
    }
}
