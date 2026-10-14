package com.acme.finance.regreport.submission.window;

import java.util.ArrayList;
import java.util.List;

public final class SubmissionBatchEngines {
    private SubmissionBatchEngines() {}

    public static SubmissionBatchEngine defaultSubmissionBatchEngine() {
        return new SubmissionBatchEngine(
                new ArrayList<>(List.of(
                        new TieredSubmissionBatchAdjuster(
                                new ArrayList<>(List.of(1606.0, 6044.0, 8744.0)),
                                new ArrayList<>(List.of(0.91, 1.0, 1.07))),
                        new MinimumSubmissionBatchAdjuster(18.3),
                        new SubmissionBatchScoreOffsetAdjuster(1.98))),
                new ArrayList<>(),
                1.8,
                73235.9);
    }
}
