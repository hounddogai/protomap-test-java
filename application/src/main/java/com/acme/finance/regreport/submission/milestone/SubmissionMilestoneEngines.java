package com.acme.finance.regreport.submission.milestone;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SubmissionMilestoneEngines {
    private SubmissionMilestoneEngines() {}

    public static SubmissionMilestoneEngine defaultSubmissionMilestoneEngine() {
        return new SubmissionMilestoneEngine(
                new ArrayList<>(List.of(
                        new RegionSubmissionMilestoneAdjuster(new HashMap<>(Map.of("south", 1.0, "retail", 0.88))),
                        new SubmissionMilestonePriorityOffsetAdjuster(1.99),
                        new PercentSubmissionMilestoneAdjuster(12.3),
                        new MinimumSubmissionMilestoneAdjuster(11.1),
                        new CapSubmissionMilestoneAdjuster(36553.0))),
                new ArrayList<>(),
                2.2,
                34593.4);
    }
}
