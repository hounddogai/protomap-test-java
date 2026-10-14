package com.acme.finance.regreport.submission.summary;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FallbackSubmissionOverrideEngines {
    private FallbackSubmissionOverrideEngines() {}

    public static FallbackSubmissionOverrideEngine defaultFallbackSubmissionOverrideEngine(Registry flags) {
        return new FallbackSubmissionOverrideEngine(
                new ArrayList<>(List.of(
                        new FlaggedFallbackSubmissionOverrideAdjuster(flags, "fallback-submission-override-capped", 1.0),
                        new CapFallbackSubmissionOverrideAdjuster(24917.0),
                        new TieredFallbackSubmissionOverrideAdjuster(
                                new ArrayList<>(List.of(1053.0, 1302.0, 2193.0, 3236.0)),
                                new ArrayList<>(List.of(0.9, 0.92, 1.13, 1.07))),
                        new ChannelFallbackSubmissionOverrideAdjuster(
                                new HashMap<>(Map.of("east", 0.85, "online", 1.3, "south", 1.32))),
                        new RoundingFallbackSubmissionOverrideAdjuster(5.0))),
                new ArrayList<>(),
                0.4,
                15964.7);
    }
}
