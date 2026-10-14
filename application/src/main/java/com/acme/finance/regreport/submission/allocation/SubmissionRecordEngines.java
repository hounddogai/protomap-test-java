package com.acme.finance.regreport.submission.allocation;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SubmissionRecordEngines {
    private SubmissionRecordEngines() {}

    public static SubmissionRecordEngine defaultSubmissionRecordEngine(Registry flags) {
        return new SubmissionRecordEngine(
                new ArrayList<>(List.of(
                        new PercentSubmissionRecordAdjuster(22.9),
                        new TieredSubmissionRecordAdjuster(
                                new ArrayList<>(List.of(3711.0, 4726.0, 6391.0, 7765.0)),
                                new ArrayList<>(List.of(0.97, 1.15, 1.06, 1.05))),
                        new FlaggedSubmissionRecordAdjuster(flags, "submission-record-legacy", 5.4),
                        new MinimumSubmissionRecordAdjuster(21.2),
                        new LabelSubmissionRecordAdjuster(new HashMap<>(Map.of("east", 0.87, "central", 0.91, "west", 0.79))))),
                new ArrayList<>(),
                1.5,
                4834.7);
    }
}
