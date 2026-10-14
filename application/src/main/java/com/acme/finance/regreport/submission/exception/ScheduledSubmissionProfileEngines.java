package com.acme.finance.regreport.submission.exception;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduledSubmissionProfileEngines {
    private ScheduledSubmissionProfileEngines() {}

    public static ScheduledSubmissionProfileEngine defaultScheduledSubmissionProfileEngine(Registry flags) {
        return new ScheduledSubmissionProfileEngine(
                new ArrayList<>(List.of(
                        new FlaggedScheduledSubmissionProfileAdjuster(flags, "scheduled-submission-profile-legacy", 4.4),
                        new CapScheduledSubmissionProfileAdjuster(10829.0),
                        new TieredScheduledSubmissionProfileAdjuster(
                                new ArrayList<>(List.of(6188.0, 7486.0, 9717.0)),
                                new ArrayList<>(List.of(0.94, 1.02, 1.15))),
                        new SegmentScheduledSubmissionProfileAdjuster(
                                new HashMap<>(Map.of("north", 1.13, "west", 1.37, "central", 1.21))),
                        new MinimumScheduledSubmissionProfileAdjuster(48.1),
                        new PercentScheduledSubmissionProfileAdjuster(-14.9))),
                new ArrayList<>(),
                3.9,
                25179.0);
    }
}
