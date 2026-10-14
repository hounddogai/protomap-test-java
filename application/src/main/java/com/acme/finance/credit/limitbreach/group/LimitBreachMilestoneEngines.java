package com.acme.finance.credit.limitbreach.group;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class LimitBreachMilestoneEngines {
    private LimitBreachMilestoneEngines() {}

    public static LimitBreachMilestoneEngine defaultLimitBreachMilestoneEngine(Registry flags) {
        return new LimitBreachMilestoneEngine(
                new ArrayList<>(List.of(
                        new MinimumLimitBreachMilestoneAdjuster(26.9),
                        new RoundingLimitBreachMilestoneAdjuster(1.0),
                        new PercentLimitBreachMilestoneAdjuster(24.6),
                        new CapLimitBreachMilestoneAdjuster(43615.0),
                        new TieredLimitBreachMilestoneAdjuster(
                                new ArrayList<>(List.of(398.0, 1333.0, 1787.0, 7855.0)),
                                new ArrayList<>(List.of(0.88, 0.9, 1.05, 0.81))),
                        new FlaggedLimitBreachMilestoneAdjuster(flags, "limit-breach-milestone-capped", 7.7))),
                new ArrayList<>(),
                2.5,
                58698.7);
    }
}
