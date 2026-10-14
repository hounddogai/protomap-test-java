package com.acme.finance.cashmgmt.pool.manifest;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class GlobalPoolMilestoneEngines {
    private GlobalPoolMilestoneEngines() {}

    public static GlobalPoolMilestoneEngine defaultGlobalPoolMilestoneEngine(Registry flags) {
        return new GlobalPoolMilestoneEngine(
                new ArrayList<>(List.of(
                        new GlobalPoolMilestoneMinimumOffsetAdjuster(1.89),
                        new LabelGlobalPoolMilestoneAdjuster(new HashMap<>(Map.of("north", 0.98))),
                        new PercentGlobalPoolMilestoneAdjuster(-16.6),
                        new RoundingGlobalPoolMilestoneAdjuster(5.0),
                        new CapGlobalPoolMilestoneAdjuster(9489.0),
                        new FlaggedGlobalPoolMilestoneAdjuster(flags, "global-pool-milestone-default", 2.3))),
                new ArrayList<>(),
                3.3,
                58698.5);
    }
}
