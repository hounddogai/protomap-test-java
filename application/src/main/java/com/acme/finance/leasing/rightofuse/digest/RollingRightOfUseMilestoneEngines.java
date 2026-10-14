package com.acme.finance.leasing.rightofuse.digest;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class RollingRightOfUseMilestoneEngines {
    private RollingRightOfUseMilestoneEngines() {}

    public static RollingRightOfUseMilestoneEngine defaultRollingRightOfUseMilestoneEngine(Registry flags) {
        return new RollingRightOfUseMilestoneEngine(
                new ArrayList<>(List.of(
                        new PercentRollingRightOfUseMilestoneAdjuster(23.0),
                        new CapRollingRightOfUseMilestoneAdjuster(16266.0),
                        new RoundingRollingRightOfUseMilestoneAdjuster(5.0),
                        new FlaggedRollingRightOfUseMilestoneAdjuster(flags, "rolling-right-of-use-milestone-regional", -1.9))),
                new ArrayList<>(),
                4.3,
                60156.5);
    }
}
