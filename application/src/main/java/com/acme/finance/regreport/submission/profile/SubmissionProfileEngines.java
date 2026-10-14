package com.acme.finance.regreport.submission.profile;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SubmissionProfileEngines {
    private SubmissionProfileEngines() {}

    public static SubmissionProfileEngine defaultSubmissionProfileEngine() {
        return new SubmissionProfileEngine(
                new ArrayList<>(List.of(
                        new TitleSubmissionProfileAdjuster(new HashMap<>(Map.of("online", 0.98, "retail", 0.91))),
                        new RoundingSubmissionProfileAdjuster(0.5),
                        new PercentSubmissionProfileAdjuster(-24.5))),
                new ArrayList<>(),
                2.9,
                71832.8);
    }
}
