package com.acme.finance.regreport.submission.exception;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AdaptiveSubmissionWindowEngines {
    private AdaptiveSubmissionWindowEngines() {}

    public static AdaptiveSubmissionWindowEngine defaultAdaptiveSubmissionWindowEngine(Registry flags) {
        return new AdaptiveSubmissionWindowEngine(
                new ArrayList<>(List.of(
                        new PercentAdaptiveSubmissionWindowAdjuster(1.2),
                        new NameAdaptiveSubmissionWindowAdjuster(
                                new HashMap<>(Map.of("west", 1.27, "retail", 1.39, "central", 0.84))),
                        new FlaggedAdaptiveSubmissionWindowAdjuster(flags, "adaptive-submission-window-default", 0.1),
                        new CapAdaptiveSubmissionWindowAdjuster(29678.0))),
                new ArrayList<>(),
                0.2,
                91185.1);
    }
}
