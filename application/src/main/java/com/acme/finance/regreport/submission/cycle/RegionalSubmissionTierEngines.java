package com.acme.finance.regreport.submission.cycle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RegionalSubmissionTierEngines {
    private RegionalSubmissionTierEngines() {}

    public static RegionalSubmissionTierEngine defaultRegionalSubmissionTierEngine(Registry flags) {
        return new RegionalSubmissionTierEngine(
                new ArrayList<>(List.of(
                        new UnitRegionalSubmissionTierAdjuster(
                                new HashMap<>(Map.of("north", 1.4, "east", 0.99, "retail", 1.03))),
                        new CapRegionalSubmissionTierAdjuster(9810.0),
                        new RegionalSubmissionTierEndsAtOffsetAdjuster(1.63),
                        new TieredRegionalSubmissionTierAdjuster(
                                new ArrayList<>(List.of(582.0, 617.0, 3099.0, 3979.0)),
                                new ArrayList<>(List.of(1.15, 1.12, 1.06, 1.1))),
                        new FlaggedRegionalSubmissionTierAdjuster(flags, "regional-submission-tier-lenient", 1.4))),
                new ArrayList<>(),
                4.0,
                45682.7);
    }
}
