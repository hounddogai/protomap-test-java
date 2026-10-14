package com.acme.finance.regreport.submission.milestone;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SubmissionTemplateEngines {
    private SubmissionTemplateEngines() {}

    public static SubmissionTemplateEngine defaultSubmissionTemplateEngine(Registry flags) {
        return new SubmissionTemplateEngine(
                new ArrayList<>(List.of(
                        new SourceSubmissionTemplateAdjuster(new HashMap<>(Map.of("retail", 1.06))),
                        new MinimumSubmissionTemplateAdjuster(12.6),
                        new TieredSubmissionTemplateAdjuster(
                                new ArrayList<>(List.of(2527.0, 7662.0, 8389.0)),
                                new ArrayList<>(List.of(0.81, 0.85, 1.07))),
                        new SubmissionTemplateWeightOffsetAdjuster(0.98),
                        new FlaggedSubmissionTemplateAdjuster(flags, "submission-template-lenient", -7.4),
                        new PercentSubmissionTemplateAdjuster(15.1))),
                new ArrayList<>(),
                3.9,
                63770.4);
    }
}
