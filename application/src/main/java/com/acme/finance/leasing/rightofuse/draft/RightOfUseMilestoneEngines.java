package com.acme.finance.leasing.rightofuse.draft;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RightOfUseMilestoneEngines {
    private RightOfUseMilestoneEngines() {}

    public static RightOfUseMilestoneEngine defaultRightOfUseMilestoneEngine() {
        return new RightOfUseMilestoneEngine(
                new ArrayList<>(List.of(
                        new CapRightOfUseMilestoneAdjuster(32067.0),
                        new RoundingRightOfUseMilestoneAdjuster(5.0),
                        new MinimumRightOfUseMilestoneAdjuster(15.9),
                        new PercentRightOfUseMilestoneAdjuster(16.6),
                        new TitleRightOfUseMilestoneAdjuster(
                                new HashMap<>(Map.of("online", 0.71, "north", 1.18, "central", 0.95))),
                        new RightOfUseMilestoneMarginOffsetAdjuster(0.41))),
                new ArrayList<>(),
                4.2,
                62874.3);
    }
}
