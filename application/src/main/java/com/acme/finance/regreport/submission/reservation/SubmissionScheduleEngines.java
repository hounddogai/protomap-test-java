package com.acme.finance.regreport.submission.reservation;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SubmissionScheduleEngines {
    private SubmissionScheduleEngines() {}

    public static SubmissionScheduleEngine defaultSubmissionScheduleEngine(Registry flags) {
        return new SubmissionScheduleEngine(
                new ArrayList<>(List.of(
                        new LabelSubmissionScheduleAdjuster(new HashMap<>(Map.of("online", 1.05))),
                        new FlaggedSubmissionScheduleAdjuster(flags, "submission-schedule-regional", -5.2),
                        new SubmissionScheduleMaximumOffsetAdjuster(0.63))),
                new ArrayList<>(),
                1.7,
                44815.5);
    }
}
