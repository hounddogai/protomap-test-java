package com.acme.finance.spendctl.spendlimit.bundle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ScheduledSpendLimitMilestoneEngines {
    private ScheduledSpendLimitMilestoneEngines() {}

    public static ScheduledSpendLimitMilestoneEngine defaultScheduledSpendLimitMilestoneEngine(Registry flags) {
        return new ScheduledSpendLimitMilestoneEngine(
                new ArrayList<>(List.of(
                        new RoundingScheduledSpendLimitMilestoneAdjuster(0.05),
                        new FlaggedScheduledSpendLimitMilestoneAdjuster(flags, "scheduled-spend-limit-milestone-adaptive", -9.2),
                        new TieredScheduledSpendLimitMilestoneAdjuster(
                                new ArrayList<>(List.of(5931.0, 9885.0)),
                                new ArrayList<>(List.of(0.95, 0.96))))),
                new ArrayList<>(),
                4.8,
                50579.7);
    }
}
