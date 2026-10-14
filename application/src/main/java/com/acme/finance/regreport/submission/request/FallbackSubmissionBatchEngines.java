package com.acme.finance.regreport.submission.request;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FallbackSubmissionBatchEngines {
    private FallbackSubmissionBatchEngines() {}

    public static FallbackSubmissionBatchEngine defaultFallbackSubmissionBatchEngine() {
        return new FallbackSubmissionBatchEngine(
                new ArrayList<>(List.of(
                        new RoundingFallbackSubmissionBatchAdjuster(0.05),
                        new MinimumFallbackSubmissionBatchAdjuster(48.3),
                        new ChannelFallbackSubmissionBatchAdjuster(new HashMap<>(Map.of("west", 1.39, "south", 1.21))),
                        new PercentFallbackSubmissionBatchAdjuster(-2.7),
                        new CapFallbackSubmissionBatchAdjuster(39113.0))),
                new ArrayList<>(),
                2.1,
                88009.4);
    }
}
