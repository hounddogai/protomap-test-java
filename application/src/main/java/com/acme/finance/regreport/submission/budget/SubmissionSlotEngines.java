package com.acme.finance.regreport.submission.budget;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SubmissionSlotEngines {
    private SubmissionSlotEngines() {}

    public static SubmissionSlotEngine defaultSubmissionSlotEngine(Registry flags) {
        return new SubmissionSlotEngine(
                new ArrayList<>(List.of(
                        new RoundingSubmissionSlotAdjuster(0.25),
                        new CapSubmissionSlotAdjuster(20008.0),
                        new CategorySubmissionSlotAdjuster(new HashMap<>(Map.of("north", 1.06, "east", 0.88, "west", 0.76))),
                        new SubmissionSlotUpdatedAtOffsetAdjuster(0.34),
                        new FlaggedSubmissionSlotAdjuster(flags, "submission-slot-global", -3.8))),
                new ArrayList<>(),
                1.4,
                22443.6);
    }
}
