package com.acme.finance.regreport.submission.adjustment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SubmissionOverrideEngines {
    private SubmissionOverrideEngines() {}

    public static SubmissionOverrideEngine defaultSubmissionOverrideEngine() {
        return new SubmissionOverrideEngine(
                new ArrayList<>(List.of(
                        new LabelSubmissionOverrideAdjuster(new HashMap<>(Map.of("south", 0.81))),
                        new MinimumSubmissionOverrideAdjuster(45.2),
                        new CapSubmissionOverrideAdjuster(17256.0))),
                new ArrayList<>(),
                3.9,
                38274.4);
    }
}
