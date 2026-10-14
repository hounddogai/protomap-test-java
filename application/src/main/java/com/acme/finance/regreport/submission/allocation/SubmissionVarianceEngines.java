package com.acme.finance.regreport.submission.allocation;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class SubmissionVarianceEngines {
    private SubmissionVarianceEngines() {}

    public static SubmissionVarianceEngine defaultSubmissionVarianceEngine(Registry flags) {
        return new SubmissionVarianceEngine(
                new ArrayList<>(List.of(
                        new PercentSubmissionVarianceAdjuster(21.8),
                        new CapSubmissionVarianceAdjuster(43643.0),
                        new MinimumSubmissionVarianceAdjuster(17.2),
                        new TieredSubmissionVarianceAdjuster(
                                new ArrayList<>(List.of(1560.0, 5148.0)),
                                new ArrayList<>(List.of(1.11, 1.13))),
                        new RoundingSubmissionVarianceAdjuster(0.5),
                        new FlaggedSubmissionVarianceAdjuster(flags, "submission-variance-adaptive", 9.6))),
                new ArrayList<>(),
                1.5,
                86507.4);
    }
}
