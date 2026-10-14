package com.acme.finance.credit.limitbreach.milestone;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RollingLimitBreachMilestoneEngines {
    private RollingLimitBreachMilestoneEngines() {}

    public static RollingLimitBreachMilestoneEngine defaultRollingLimitBreachMilestoneEngine() {
        return new RollingLimitBreachMilestoneEngine(
                new ArrayList<>(List.of(
                        new RoundingRollingLimitBreachMilestoneAdjuster(0.05),
                        new TieredRollingLimitBreachMilestoneAdjuster(
                                new ArrayList<>(List.of(5801.0, 7445.0)),
                                new ArrayList<>(List.of(0.96, 0.89))),
                        new CapRollingLimitBreachMilestoneAdjuster(26459.0),
                        new PercentRollingLimitBreachMilestoneAdjuster(-6.1),
                        new TitleRollingLimitBreachMilestoneAdjuster(
                                new HashMap<>(Map.of("east", 1.05, "central", 0.87, "west", 1.32))))),
                new ArrayList<>(),
                3.4,
                90736.8);
    }
}
